package Prac4;

class Report implements Document {
    @Override
    public void open() {
        System.out.println("Opening Report: Loading data and charts..."); // [cite: 12]
    }
}

class Resume implements Document {
    @Override
    public void open() {
        System.out.println("Opening Resume: Displaying professional experience..."); // [cite: 13]
    }
}

class Letter implements Document {
    @Override
    public void open() {
        System.out.println("Opening Letter: Reading recipient address and content..."); // [cite: 14]
    }
}

// Дополнительный тип документа [cite: 25]
class Invoice implements Document {
    @Override
    public void open() {
        System.out.println("Opening Invoice: Calculating total amounts and taxes..."); // [cite: 25]
    }
}