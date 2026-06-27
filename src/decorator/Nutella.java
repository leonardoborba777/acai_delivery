package decorator;

public class Nutella extends AcaiDecorator {

    public Nutella(Acai acai) {
        super(acai);
    }

    @Override
    public String getDescricao() {
        return acai.getDescricao() + " + Nutella";
    }

    @Override
    public double getPreco() {
        return acai.getPreco() + 4.0;
    }
}