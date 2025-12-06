public class Material {

    private String titulo;
    private String autor;

    public Material(String autor, String titulo){

        this.autor = autor;
        this.titulo = titulo;
    }


    public String getAutor() {
        return autor;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String toString() {
        return "Autor: " + this.autor + " - Titulo: " + this.titulo;
    }

}