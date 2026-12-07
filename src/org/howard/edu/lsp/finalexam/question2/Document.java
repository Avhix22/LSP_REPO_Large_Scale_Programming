package org.howard.edu.lsp.finalexam.question2;

/**
 * Product interface of the Factory Method pattern: a document that can be
 * generated. Each document format is a separate class implementing this
 * interface.
 */
public interface Document {

    /**
     * Generates this document. No file is produced; generation is represented
     * by a message.
     *
     * @return a message describing the generated document
     */
    String generate();
}
