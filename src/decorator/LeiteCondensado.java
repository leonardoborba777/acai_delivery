package decorator;

public class LeiteCondensado extends AcaiDecorator {

    public LeiteCondensado(Acai acai) {
        super(acai);
    }

    @Override
    public String getDescricao() {
        return acai.getDescricao() + " + Leite Condensado";
    }

    @Override
    public double getPreco() {
        return acai.getPreco() + 2.5;
    }
}