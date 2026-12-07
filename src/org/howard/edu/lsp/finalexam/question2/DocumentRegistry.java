package org.howard.edu.lsp.finalexam.question2;

/**
 * Singleton that keeps the application-wide count of generated documents.
 *
 * <p>Exactly one instance exists. The constructor is private, so application
 * code cannot create another one, and every caller obtains the shared instance
 * through {@link #getInstance()}. The instance is created when the class is
 * loaded (eager initialization), which the JVM guarantees happens only once,
 * even with several threads.</p>
 */
public final class DocumentRegistry {

    /** The single shared instance, created when the class is loaded. */
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();

    /** Number of documents generated in the whole application. */
    private int documentCount = 0;

    /**
     * Private constructor: prevents any other class from creating a registry.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the single, application-wide registry.
     *
     * @return the shared {@code DocumentRegistry} instance; always the same object
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Records that one document was generated successfully.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns how many documents have been generated in the application.
     *
     * @return the application-wide document count
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
