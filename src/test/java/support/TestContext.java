package support;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe para armazenar dados entre steps durante a execução dos testes.
 * Funciona como um contexto compartilhado para salvar e recuperar valores (Tags).
 */
public class TestContext {

    private Map<String, String> tags;

    public TestContext() {
        this.tags = new HashMap<>();
    }

    /**
     * Salva um valor com uma tag específica
     * @param key Nome da tag
     * @param value Valor a ser salvo
     */
    public void setTag(String key, String value) {
        tags.put(key, value);
        System.out.println("[TestContext] Tag salva: " + key + " = " + value);
    }

    /**
     * Recupera o valor de uma tag
     * @param key Nome da tag
     * @return Valor salvo ou null se não existir
     */
    public String getTag(String key) {
        String value = tags.get(key);
        if (value == null) {
            System.out.println("[TestContext] AVISO: Tag '" + key + "' não encontrada!");
        }
        return value;
    }

    /**
     * Verifica se uma tag existe
     * @param key Nome da tag
     * @return true se existe, false caso contrário
     */
    public boolean hasTag(String key) {
        return tags.containsKey(key);
    }

    /**
     * Remove uma tag específica
     * @param key Nome da tag
     */
    public void removeTag(String key) {
        tags.remove(key);
        System.out.println("[TestContext] Tag removida: " + key);
    }

    /**
     * Limpa todas as tags salvas
     */
    public void clearTags() {
        tags.clear();
        System.out.println("[TestContext] Todas as tags foram limpas");
    }

    /**
     * Retorna todas as tags salvas (útil para debug)
     * @return Map com todas as tags
     */
    public Map<String, String> getAllTags() {
        return new HashMap<>(tags);
    }

    /**
     * Imprime todas as tags salvas no console
     */
    public void printAllTags() {
        System.out.println("\n=== TAGS SALVAS NO CONTEXTO ===");
        if (tags.isEmpty()) {
            System.out.println("(Nenhuma tag salva)");
        } else {
            tags.forEach((key, value) ->
                    System.out.println("  " + key + " = " + value)
            );
        }
        System.out.println("================================\n");
    }
}