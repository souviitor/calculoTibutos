public record Cultura(int cult) implements CalculoTribultos {

    @Override
    public double getTributos() {
        return cult * 0.04;
    }
}
