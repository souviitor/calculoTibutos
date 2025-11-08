public record Vestuario(int vest) implements CalculoTribultos {

    @Override
    public double getTributos() {
        return vest * 0.025 ;
    }
}
