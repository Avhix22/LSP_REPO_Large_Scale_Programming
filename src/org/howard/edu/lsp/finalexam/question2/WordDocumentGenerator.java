package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator: a generator that produces Word documents.
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new Word document.
     *
     * @return a new {@link WordDocument}
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
