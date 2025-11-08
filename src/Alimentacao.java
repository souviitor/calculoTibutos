public record Alimentacao(int alim) implements CalculoTribultos {

    @Override
    public double getTributos() {
        return alim * 0.01;
    }



}
