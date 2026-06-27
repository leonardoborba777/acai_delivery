package decorator;

public abstract class AcaiDecorator implements Acai {

    protected Acai acai;

    public AcaiDecorator(Acai acai) {
        this.acai = acai;
    }

    @Override
    public String getDescricao() {
        return acai.getDescricao();
    }

    @Override
    public double getPreco() {
        return acai.getPreco();
    }
}