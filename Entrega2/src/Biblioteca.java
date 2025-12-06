import java.util.ArrayList;

public class Biblioteca {

    private ArrayList <Material> materiais = new ArrayList<>();

    private String error;


    public boolean addMaterial(Material material){
        
       
        if (! this.ValiarMaterial(material)){
            return false;
        }
       
        materiais.add(material);
        return true;
    }

    public void RemoveMaterial(Material material){

        materiais.add(material);
    }

    public ArrayList <Material> getMateriais (){
        return materiais;
    }

    public boolean ValiarMaterial( Material material){
        

        if (material.getAutor().isEmpty()){
            this.error = "O Material não tem autor.";
            return false;
        }

        if (material.getTitulo().isEmpty()){
            this.error = "O Material não tem Título.";
            return false;
        }

        if (material instanceof Livro) {
            Livro  livro = (Livro) material;
            if (livro.getGenero() == null){
                this.error = "Genero não escolhido.";
                return false;
            }
        }

        if (material instanceof Revista) {
            Revista  revista = (Revista) material;            
            if (revista.getNumero()<= 0 ){       
                this.error = "Adicione um número a edição.";
                return false;
            }
        }

        return true;
    }

    
    public String getError() {
        return error;
    }
        

}
