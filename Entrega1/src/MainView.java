import javax.swing.*;



public class MainView extends JFrame {

    private String [][] livros = new String[100][2];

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
            String[] livro = dialog.getLivro();

            if (this.addLivro(livro))
            {                            
                JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Livro " + livro[1] + " adicionado com sucesso!" ,  // mensagem
                    "Sucesso",              // título
                    JOptionPane.INFORMATION_MESSAGE   // tipo de ícone
                );
                
            }
            

        });
    }

    private void listarButtonEvent(JButton btn)
    {
        
        btn.addActionListener(e-> {
            ListaView dialog = new ListaView(this, livros);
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

    private boolean addLivro(String[] livro){

        boolean adicionado = false;

        if (livro == null){
            return false;
        }
        
        for (int i =0; i<100;i++)
        {
            if (livros[i][0] == null )
            {
                livros[i] = livro;
                adicionado = true;
                return adicionado;
            }
        }
        return adicionado;

    }

    

    private boolean RemoveLivro(){

        String titulo = JOptionPane.showInputDialog("Digite o titulo do livro a ser removido:");

        boolean removido = false;
        for (int i = 0; i<100;i++)
        {
            if (livros[i][0] != null )
            {
                if(livros[i][1].equals(titulo))
                {
                    int opcao = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir o livro " + livros[i][1] + " ?", "Confirmação", JOptionPane.YES_NO_OPTION);

                    if (opcao == JOptionPane.YES_OPTION) {
                        livros[i][0] = null;
                        livros[i][1] = null;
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
        }
        return removido;

    }

    private void PesquisaLivro(){

        String titulo = JOptionPane.showInputDialog("Digite o titulo do livro a ser pesquisado:");

        boolean encontrado = false;
        for (int i = 0; i<100;i++)
        {
            if (livros[i][0] != null )
            {
                if(livros[i][1].equals(titulo))
                {
                    

                    JOptionPane.showMessageDialog(
                        this,        // janela pai (ex: this ou null)
                        "Livro: " + livros[i][1] + " do autor: " + livros[i][0] +  " encontra-se na base de dados!" ,  // mensagem
                        "Sucesso",              // título
                        JOptionPane.INFORMATION_MESSAGE   // tipo de ícone
                    );
                    encontrado = true;
                    return;
                }                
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
