package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator: a generator that produces Text documents.
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new Text document.
     *
     * @return a new {@link TextDocument}
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
