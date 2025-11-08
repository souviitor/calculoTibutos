public record SaudeBemEstar(int sbe) implements CalculoTribultos {

    @Override
    public double getTributos() {
        return sbe * 0.015;
    }
}
