public class Informacoes implements Comparable <Informacoes> {
    //constructor
    private String nome;
    private String curso;
    private double nota;

    public Informacoes(String nome, String curso, double nota){
        //stances
        this.nome = nome;
        this.curso = curso;
        this.nota = nota;
    }
    //setters e getters
    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public String getCurso(){
        return curso;
    }

    public void setCurso(String curso){
        this.curso=curso;
    }

    public double getNota(){
        return nota;
    }

    public void setNota(double nota){
        this.nota=nota;
    }

    //Fim getters e setters
    //toString()
    public String toString() {
        return "Informacoes{" +
                "nome='" + nome + '\'' +
                ", curso='" + curso + '\'' +
                ", nota=" + nota +
                '}';
    }

            //Comparable

        public int compareTo(Informacoes informacoes){
                return this.nome.compareTo(informacoes.getNome());
        }
            //Comparator
       
        
}
