package support;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

/**
 * Classe utilitária para manipulação de JSON.
 * Permite alterar campos em JSONs dinamicamente usando JsonPath.
 */
public class JsonHelper {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Altera o valor de um campo em um JSON usando notação de ponto (dot notation)
     * Exemplo: alterarCampo(json, "info_pix.txid", "novo_valor")
     *
     * @param json String JSON original
     * @param caminho Caminho do campo usando notação de ponto (ex: "campo.subcampo")
     * @param novoValor Novo valor a ser definido
     * @return String JSON modificado
     */
    public static String alterarCampo(String json, String caminho, String novoValor) {
        try {
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

            String[] niveis = caminho.split("\\.");
            JsonObject atual = jsonObject;

            // Navega até o penúltimo nível
            for (int i = 0; i < niveis.length - 1; i++) {
                String nivel = niveis[i];

                if (!atual.has(nivel)) {
                    // Se o campo não existe, cria um novo objeto
                    atual.add(nivel, new JsonObject());
                }

                JsonElement elemento = atual.get(nivel);
                if (elemento.isJsonObject()) {
                    atual = elemento.getAsJsonObject();
                } else {
                    // Se não é um objeto, substitui por um objeto
                    JsonObject novoObjeto = new JsonObject();
                    atual.add(nivel, novoObjeto);
                    atual = novoObjeto;
                }
            }

            // Altera o último campo
            String ultimoCampo = niveis[niveis.length - 1];
            atual.add(ultimoCampo, converterParaJsonPrimitive(novoValor));

            return gson.toJson(jsonObject);

        } catch (Exception e) {
            System.err.println("Erro ao alterar campo '" + caminho + "' no JSON: " + e.getMessage());
            throw new RuntimeException("Falha ao alterar campo JSON: " + caminho, e);
        }
    }

    /**
     * Converte uma string para o tipo primitivo JSON apropriado
     * @param valor Valor como string
     * @return JsonPrimitive com o tipo correto
     */
    private static JsonPrimitive converterParaJsonPrimitive(String valor) {
        // Tenta converter para número
        try {
            if (valor.contains(".")) {
                return new JsonPrimitive(Double.parseDouble(valor));
            } else {
                return new JsonPrimitive(Long.parseLong(valor));
            }
        } catch (NumberFormatException e) {
            // Não é número, continua...
        }

        // Verifica se é booleano
        if (valor.equalsIgnoreCase("true") || valor.equalsIgnoreCase("false")) {
            return new JsonPrimitive(Boolean.parseBoolean(valor));
        }

        // Trata como string
        return new JsonPrimitive(valor);
    }

    /**
     * Extrai o valor de um campo do JSON
     * @param json String JSON
     * @param caminho Caminho do campo usando notação de ponto
     * @return Valor do campo como String
     */
    public static String obterValor(String json, String caminho) {
        try {
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

            String[] niveis = caminho.split("\\.");
            JsonElement elemento = jsonObject;

            for (String nivel : niveis) {
                if (elemento.isJsonObject()) {
                    elemento = elemento.getAsJsonObject().get(nivel);
                    if (elemento == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            }

            return elemento.isJsonPrimitive() ? elemento.getAsString() : elemento.toString();

        } catch (Exception e) {
            System.err.println("Erro ao obter valor do campo '" + caminho + "': " + e.getMessage());
            return null;
        }
    }

    /**
     * Valida se um JSON é válido
     * @param json String JSON
     * @return true se válido, false caso contrário
     */
    public static boolean isJsonValido(String json) {
        try {
            JsonParser.parseString(json);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Formata um JSON com indentação
     * @param json String JSON
     * @return JSON formatado
     */
    public static String formatarJson(String json) {
        try {
            JsonElement elemento = JsonParser.parseString(json);
            return gson.toJson(elemento);
        } catch (Exception e) {
            System.err.println("Erro ao formatar JSON: " + e.getMessage());
            return json;
        }
    }

    /**
     * Adiciona um campo no JSON se ele não existir
     * @param json String JSON original
     * @param caminho Caminho do campo
     * @param valor Valor a ser adicionado
     * @return JSON modificado
     */
    public static String adicionarCampoSeNaoExistir(String json, String caminho, String valor) {
        try {
            String valorAtual = obterValor(json, caminho);
            if (valorAtual == null) {
                return alterarCampo(json, caminho, valor);
            }
            return json;
        } catch (Exception e) {
            System.err.println("Erro ao adicionar campo: " + e.getMessage());
            return json;
        }
    }

    /**
     * Remove um campo do JSON
     * @param json String JSON original
     * @param caminho Caminho do campo a ser removido
     * @return JSON modificado
     */
    public static String removerCampo(String json, String caminho) {
        try {
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

            String[] niveis = caminho.split("\\.");
            JsonObject atual = jsonObject;

            // Navega até o penúltimo nível
            for (int i = 0; i < niveis.length - 1; i++) {
                String nivel = niveis[i];
                if (!atual.has(nivel)) {
                    return json; // Campo não existe
                }
                atual = atual.getAsJsonObject(nivel);
            }

            // Remove o último campo
            String ultimoCampo = niveis[niveis.length - 1];
            atual.remove(ultimoCampo);

            return gson.toJson(jsonObject);

        } catch (Exception e) {
            System.err.println("Erro ao remover campo: " + e.getMessage());
            return json;
        }
    }
}