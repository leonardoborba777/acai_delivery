package decorator;

public class Granola extends AcaiDecorator {

    public Granola(Acai acai) {
        super(acai);
    }

    @Override
    public String getDescricao() {
        return acai.getDescricao() + " + Granola";
    }

    @Override
    public double getPreco() {
        return acai.getPreco() + 2.0;
    }
}