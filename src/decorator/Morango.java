package decorator;

public class Morango extends AcaiDecorator {

    public Morango(Acai acai) {
        super(acai);
    }

    @Override
    public String getDescricao() {
        return acai.getDescricao() + " + Morango";
    }

    @Override
    public double getPreco() {
        return acai.getPreco() + 3.0;
    }
}