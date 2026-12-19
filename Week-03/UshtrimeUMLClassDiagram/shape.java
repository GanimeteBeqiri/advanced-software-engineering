public abstract shape {
    public string color;

    public shape(string color) {
        this.color = color;
    }

    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}