

public class Livro extends Material {

    private Genero genero;

    public Livro(String autor, String titulo, Genero genero){
        super(autor, titulo);
        this.genero = genero;
    }



    public Genero getGenero() {
        return genero;
    }


    public void setGenero(Genero genero) {
        this.genero = genero;
    }


    @Override
    public String toString() {
        return super.toString() + " - Genero: " + this.genero.toString();
    }

    
}
