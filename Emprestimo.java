public class Emprestimo implements Registravel {
    private Jogo jogo;
    private Pessoa pessoa;

    public Emprestimo(Jogo jogo, Pessoa pessoa){
        this.jogo=jogo;
        this.pessoa=pessoa;
    }
    @Override
    public void registrar(){
        jogo.emprestar();
    }
    public void devolver(){
        jogo.devolver();
    }
    @Override
    public String toString(){
        return jogo.getNome()+" -> "+pessoa.getNome();
    }
}
