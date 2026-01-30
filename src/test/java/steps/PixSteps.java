package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.*;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import support.JsonHelper;
import support.TestContext;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class PixSteps {

    private TestContext context;
    private RequestSpecification request;
    private Response response;
    private String baseUrl;
    private String endpoint;
    private String requestBody;

    public PixSteps(TestContext context) {
        this.context = context;
        this.request = RestAssured.given()
                .filter(new AllureRestAssured()) // Adiciona logs detalhados no Allure
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }

    @Step("Configurar host base: {host}")
    @Dado("que configuro o host base {string}")
    public void queConfiguroHostBase(String host) {
        this.baseUrl = host;
        RestAssured.baseURI = host;
        Allure.parameter("Host Base", host);
    }

    @Step("Configurar endpoint: {endpoint}")
    @Dado("que configuro o endpoint {string}")
    public void queConfiguroEndpoint(String endpoint) {
        this.endpoint = endpoint;
        Allure.parameter("Endpoint", endpoint);
    }

    @Step("Carregar payload do arquivo: {nomeArquivo}")
    @Dado("que carrego o payload do arquivo {string}")
    public void queCarregoPayloadDoArquivo(String nomeArquivo) throws Exception {
        String caminhoArquivo = "src/test/resources/payloads/" + nomeArquivo;
        this.requestBody = new String(java.nio.file.Files.readAllBytes(
                java.nio.file.Paths.get(caminhoArquivo)));
        Allure.addAttachment("Payload Original", "application/json", this.requestBody, "json");
    }

    @Step("Alterar campos no payload")
    @Dado("que altero os campos abaixo")
    public void queAlteroOsCamposAbaixo(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        StringBuilder alteracoes = new StringBuilder();
        for (Map<String, String> row : rows) {
            String campo = row.get("CAMPO");
            String valor = row.get("VALOR");

            this.requestBody = JsonHelper.alterarCampo(this.requestBody, campo, valor);
            alteracoes.append(campo).append(" = ").append(valor).append("\n");
            Allure.parameter(campo, valor);
        }
        Allure.addAttachment("Campos Alterados", alteracoes.toString());
    }

    @Step("Alterar campos usando tags salvas")
    @Dado("que altero os campos usando tags")
    public void queAlteroOsCamposUsandoTags(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        StringBuilder alteracoes = new StringBuilder();
        for (Map<String, String> row : rows) {
            String campo = row.get("CAMPO");
            String tag = row.get("TAG");

            String valorSalvo = context.getTag(tag);
            assertNotNull("Tag '" + tag + "' não encontrada no contexto", valorSalvo);

            this.requestBody = JsonHelper.alterarCampo(this.requestBody, campo, valorSalvo);
            alteracoes.append(campo).append(" = ").append(valorSalvo).append(" (TAG:").append(tag).append(")\n");
            Allure.parameter(campo, valorSalvo);
        }
        Allure.addAttachment("Campos Alterados com Tags", alteracoes.toString());
    }

    @Step("Substituir path parameter {paramName} pela tag {tag}")
    @Dado("que substituo o path parameter {string} pelo valor da tag {string}")
    public void queSubstitutoPathParameterPeloValorDaTag(String paramName, String tag) {
        String valorSalvo = context.getTag(tag);
        assertNotNull("Tag '" + tag + "' não encontrada no contexto", valorSalvo);
        this.endpoint = this.endpoint.replace("{" + paramName + "}", valorSalvo);
        Allure.parameter("Path Parameter", paramName + " = " + valorSalvo);
    }

    @Step("Enviar requisição POST")
    @Quando("envio uma requisição POST")
    public void envioUmaRequisicaoPOST() {
        Allure.addAttachment("Request Body", "application/json", this.requestBody, "json");

        this.response = request
                .body(this.requestBody)
                .when()
                .post(this.endpoint);

        attachResponse();
    }

    @Step("Enviar requisição GET")
    @Quando("envio uma requisição GET")
    public void envioUmaRequisicaoGET() {
        this.response = request
                .when()
                .get(this.endpoint);

        attachResponse();
    }

    @Step("Enviar requisição DELETE")
    @Quando("envio uma requisição DELETE")
    public void envioUmaRequisicaoDELETE() {
        this.response = request
                .when()
                .delete(this.endpoint);

        attachResponse();
    }

    @Step("Validar status code: {statusCode}")
    @Entao("o status code da resposta deve ser {int}")
    public void oStatusCodeDaRespostaDeveSer(int statusCode) {
        Allure.parameter("Status Code Esperado", statusCode);
        Allure.parameter("Status Code Atual", response.getStatusCode());
        assertEquals("Status code diferente do esperado",
                statusCode, response.getStatusCode());
    }

    @Step("Validar campos da resposta")
    @Entao("validar os campos da resposta")
    public void validarOsCamposDaResposta(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        StringBuilder validacoes = new StringBuilder();
        for (Map<String, String> row : rows) {
            String campo = row.get("CAMPO");
            String valorEsperado = row.get("VALOR");

            String valorAtual = response.jsonPath().getString(campo);
            assertEquals("Campo '" + campo + "' com valor incorreto",
                    valorEsperado, valorAtual);

            validacoes.append("✓ ").append(campo).append(" = ").append(valorAtual).append("\n");
            Allure.parameter(campo, valorAtual);
        }
        Allure.addAttachment("Validações Realizadas", validacoes.toString());
    }

    @Step("Salvar valores dos campos em tags")
    @Entao("salvar os valores dos campos abaixo")
    public void salvarOsValoresDosCamposAbaixo(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        StringBuilder tagsSalvas = new StringBuilder();
        for (Map<String, String> row : rows) {
            String campo = row.get("CAMPO");
            String tag = row.get("TAG");

            String valor = response.jsonPath().getString(campo);
            assertNotNull("Campo '" + campo + "' não encontrado na resposta", valor);

            context.setTag(tag, valor);
            tagsSalvas.append(tag).append(" = ").append(valor).append("\n");
            Allure.parameter(tag, valor);
        }
        Allure.addAttachment("Tags Salvas", tagsSalvas.toString());
    }

    // Método auxiliar para anexar response no Allure
    @Attachment(value = "Response", type = "application/json")
    private String attachResponse() {
        String responseBody = response.getBody().asString();
        Allure.parameter("Status Code", response.getStatusCode());
        Allure.parameter("Response Time", response.getTime() + "ms");
        return responseBody;
    }

    // ... outros métodos seguem o mesmo padrão com @Step
}