import javax.swing.*;



public class MainView extends JFrame {

    private Biblioteca biblioteca = new Biblioteca();

    public MainView(){

        setTitle("Sistema de Biblioteca");
        setSize(300,400 );
        setLocationRelativeTo(null);
        JPanel mainPanel = new JPanel();

        mainPanel.setSize(300, 400);
        mainPanel.setLayout(null);

        JLabel lblMain = new JLabel();
        lblMain.setText("Selecione uma das opções a Seguir");
        lblMain.setBounds(50,10,220,50);

        mainPanel.add(lblMain);

        addButtons(mainPanel);



        
        add(mainPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    private void addButtons(JPanel panel)
    {

        Integer startPosition = 50;
        Integer addPosition = 60;
        Integer yPosition = 70;
        Integer width = 150;
        JButton btnAdicionarLivro = new JButton("Adicionar Livro");
        btnAdicionarLivro.setBounds(yPosition,startPosition,width,50);
        addButtonEvent (btnAdicionarLivro);
        startPosition += addPosition;
        JButton btnPesquisarLivro = new JButton("Pesquisar Livro");
        btnPesquisarLivro.setBounds(yPosition,startPosition,width,50);
        pesquisarButtonEvent( btnPesquisarLivro);
        startPosition += addPosition;
        JButton btnExcluirLivro = new JButton("Excluir Livro");
        btnExcluirLivro.setBounds(yPosition,startPosition,width,50);
        removerButtonEvent(btnExcluirLivro);
        startPosition += addPosition;
        JButton btnListarLivros = new JButton("Listar Livros");
        btnListarLivros.setBounds(yPosition,startPosition,width,50);
        listarButtonEvent(btnListarLivros);
        startPosition += addPosition;
        JButton btnSairSistema = new JButton("Sair do Sistema");
        btnSairSistema.setBounds(yPosition,startPosition,width,50);
        sairButtonEvent(btnSairSistema);
        startPosition += addPosition;

        panel.add(btnAdicionarLivro);
        panel.add(btnPesquisarLivro);
        panel.add(btnExcluirLivro);
        panel.add(btnListarLivros);
        panel.add(btnSairSistema);

    }
    private void sairButtonEvent(JButton btn)
    {

         btn.addActionListener(e-> {
            dispose();
        });

    }

    private void addButtonEvent(JButton btn)
    {
        
        btn.addActionListener(e-> {
            AddView dialog = new AddView(this);
            dialog.setVisible(true);
            Material material = dialog.getMaterial();

            if (this.addMaterial(material))
            {                            
                JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Livro " + material.getTitulo() + " adicionado com sucesso!" ,  // mensagem
                    "Sucesso",              // título
                    JOptionPane.INFORMATION_MESSAGE   // tipo de ícone
                );
                
            }
            

        });
    }

    private void listarButtonEvent(JButton btn)
    {
        
        btn.addActionListener(e-> {
            ListaView dialog = new ListaView(this, biblioteca);
            dialog.setVisible(true);
        });
    }


    private void removerButtonEvent(JButton btn)
    {
        
        btn.addActionListener(e-> {

            if(!this.RemoveLivro()){
              JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Livro não encontrado ou não removido da base de dados!" ,  // mensagem
                    "Erro",              // título
                    JOptionPane.ERROR_MESSAGE   // tipo de ícone
                );
            }
                        
        });
    }


    private void pesquisarButtonEvent(JButton btn)
    {
        
        btn.addActionListener(e-> {
            this.PesquisaLivro(); ;            
        });
    }

    private boolean addMaterial(Material material){
    
        if(biblioteca.addMaterial(material)) {

            return true;

        }else{

            JOptionPane.showMessageDialog(
                this,        // janela pai (ex: this ou null)
                biblioteca.getError() ,  // mensagem
                "Error",              // título
                JOptionPane.ERROR_MESSAGE    // tipo de ícone
            );
            return false;

        }

    }

    

    private boolean RemoveLivro(){

        String titulo = JOptionPane.showInputDialog("Digite o titulo do livro a ser removido:");

        boolean removido = false;
        for (int i = 0; i<biblioteca.getMateriais().size();i++)
        {

            if( biblioteca.getMateriais().get(i).getTitulo().equals(titulo) )
            {
                int opcao = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir o livro " + biblioteca.getMateriais().get(i).getTitulo() + " ?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (opcao == JOptionPane.YES_OPTION) {
                    biblioteca.getMateriais().remove(i);
                    removido = true;
                    JOptionPane.showMessageDialog(
                        this,        // janela pai (ex: this ou null)
                        "Livro removido com sucesso da base de dados!" ,  // mensagem
                        "Sucesso",              // título
                        JOptionPane.INFORMATION_MESSAGE   // tipo de ícone
                    );
                }
                return removido;
            }            
        }
        return removido;

    }

    private void PesquisaLivro(){

        String titulo = JOptionPane.showInputDialog("Digite o titulo do livro a ser pesquisado:");

        boolean encontrado = false;
        for (int i = 0; i<biblioteca.getMateriais().size();i++)
        {
            if( biblioteca.getMateriais().get(i).getTitulo().equals(titulo) ){
                JOptionPane.showMessageDialog(
                        this,        // janela pai (ex: this ou null)
                        "Livro: " + biblioteca.getMateriais().get(i).getTitulo() + " do autor: " + biblioteca.getMateriais().get(i).getAutor() +  " encontra-se na base de dados!" ,  // mensagem
                        "Sucesso",              // título
                        JOptionPane.INFORMATION_MESSAGE   // tipo de ícone
                    );
                    encontrado = true;
                    return;

            }

        }
        
        if(!encontrado){
              JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Livro não encontrado na base de dados!" ,  // mensagem
                    "Erro",              // título
                    JOptionPane.ERROR_MESSAGE   // tipo de ícone
                );
        }

    }

}
