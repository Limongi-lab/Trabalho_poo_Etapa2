public class Jogo {
    private String nome;
    private String categoria;
    private boolean emprestado;

    public Jogo(String nome, String categoria){
        this.nome=nome;
        this.categoria=categoria;
        this.emprestado=false;
    }
    public String getNome(){ return nome; }
    public String getCategoria(){ return categoria; }
    public boolean isEmprestado(){ return emprestado; }
    public void emprestar(){ emprestado=true; }
    public void devolver(){ emprestado=false; }
    @Override
    public String toString(){ return nome+" ("+categoria+")"; }
 }
