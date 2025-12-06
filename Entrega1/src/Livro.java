public class Livro {

    private String titulo;
    private String autor;
    private String error;

    public Livro(String autor, String titulo){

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
    public String getError() {
        return error;
    }


    public boolean validarDados() {
        
        boolean dadosValidos = true;

        dadosValidos = this.isTituloValido();

        dadosValidos = this.isAutorValido();
                
        return dadosValidos;
    }

    private boolean isTituloValido(){

        if( titulo.isEmpty()){
            
            error = "O titulo está vazio, favor adicionar um titulo!";
            return  false;
        }
        return true;

    }

    private boolean isAutorValido(){
        
        if( autor.isEmpty()){
            
            error = "O autor está vazio, favor adicionar um titulo!";
            return  false;
        }
        return true;

    }


    
}
