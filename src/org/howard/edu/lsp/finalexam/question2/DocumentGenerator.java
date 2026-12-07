package org.howard.edu.lsp.finalexam.question2;

/**
 * Creator class of the Factory Method pattern.
 *
 * <p>{@link #generate()} contains the generation steps that are the same for
 * every format: create the document, generate it, and record it in the shared
 * {@link DocumentRegistry}. The one step that varies, choosing which kind of
 * {@link Document} to create, is the abstract factory method
 * {@link #createDocument()}, which each subclass implements. The generation
 * code therefore has no document-type conditional logic and never names a
 * concrete document class.</p>
 *
 * <p>Every generator uses the single {@code DocumentRegistry} instance, so all
 * generators report the same application-wide count.</p>
 */
public abstract class DocumentGenerator {

    /** The shared, application-wide registry (the Singleton instance). */
    private final DocumentRegistry registry = DocumentRegistry.getInstance();

    /**
     * Factory method: creates the document this generator produces.
     * Subclasses decide which concrete {@link Document} class to instantiate.
     *
     * @return a new document; must not be null
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then records it in the shared
     * registry. The count is incremented exactly once, and only after the
     * document was generated successfully; if creation or generation fails,
     * the count is unchanged.
     *
     * @return the generation message, for example "Generating PDF document"
     * @throws IllegalStateException if the factory method returns null
     */
    public final String generate() {
        Document document = createDocument();
        if (document == null) {
            throw new IllegalStateException("createDocument() returned null");
        }
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    /**
     * Returns the application-wide number of generated documents. Every
     * generator returns the same value because they share one registry.
     *
     * @return the shared document count
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
