package Prac4;

class ReportCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Report(); // [cite: 18]
    }
}

class ResumeCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Resume(); // [cite: 19]
    }
}

class LetterCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Letter(); // [cite: 20]
    }
}

// Фабрика для Invoice [cite: 25]
class InvoiceCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new Invoice();
    }
}