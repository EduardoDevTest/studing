package support;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Classe de Hooks do Cucumber para configurações antes e depois de cada cenário
 */
public class Hooks {

    private TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("\n================================================");
        System.out.println("🚀 INICIANDO CENÁRIO: " + scenario.getName());
        System.out.println("📋 Tags: " + scenario.getSourceTagNames());
        System.out.println("================================================\n");

        // Limpa as tags do contexto antes de cada cenário
        context.clearTags();
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("\n================================================");
        System.out.println("📊 Status: " + scenario.getStatus());

        if (scenario.isFailed()) {
            System.out.println("❌ CENÁRIO FALHOU: " + scenario.getName());

            // Imprime todas as tags salvas para debug
            context.printAllTags();
        } else {
            System.out.println("✅ CENÁRIO PASSOU: " + scenario.getName());
        }

        System.out.println("================================================\n");
    }
}