package main;

import dao.UsuarioDAO_novo;
import model.Usuario;
import java.util.Scanner;

public class Main{ 
        
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        UsuarioDAO_novo dao = new UsuarioDAO_novo();
        int opcao;
        System.out.println("===== BEM-VINDO AO SISTEMA =====");
        
        while(true){
            System.out.println("Escolha uma opção abaixo: ");
            
            System.out.println("[1] Cadastrar usuário");
            System.out.println("[2] Listar usuário");        
            System.out.println("[3] Atualizar usuário");
            System.out.println("[4] Remover usuário");
            System.out.println("[5] Buscar por e-mail");
            System.out.println("[6] Buscar por ID");
            System.out.println("[0] Sair ");
            
            opcao = entrada.nextInt();
            
            switch(opcao){
               
                case 1:
                    entrada.nextLine();

                    System.out.println("Digite as informações abaixo: ");

                    System.out.println("Nome: ");
                    String nome = entrada.nextLine();

                    System.out.println("Email: ");
                    String email = entrada.nextLine();
                    
                    Usuario usaurio = new Usuario(nome, email);
                    dao.salvar(usaurio);
                    
                    System.out.println("--------------------------------------");
                    System.out.println("Usuário salvo com sucesso!");
                    System.out.println("--------------------------------------");
                    
                    break;
                case 2:
                    System.out.println("Lista de usuários: ");
              
                    if(dao.listar().isEmpty()){
                        System.out.println("Nenhum usuário encontrado! ");
                    } else {
                        for(Usuario u : dao.listar()){
                            System.out.println(u);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Digite o id do usuário: ");
                    int idAtualizar = entrada.nextInt();
                    entrada.nextLine();
                    
                    System.out.println("Novo email: ");
                    String novoEmail = entrada.nextLine();
                    
                    dao.atualizarEmail(idAtualizar, novoEmail);
                    
                    System.out.println("--------------------------------------");
                    System.out.println("Email atualizado com sucesso!");
                    System.out.println("--------------------------------------");
                    
                    break;
                case 4:
                    System.out.println("Digite o id do usuário: ");
                    int idRemover = entrada.nextInt();
                    entrada.nextLine();
                    
                    dao.deletar(idRemover);
                    
                    System.out.println("--------------------------------------");
                    System.out.println("Usuário removido com sucesso!");
                    System.out.println("--------------------------------------");
                    break;
                case 5:
                    entrada.nextLine();
                    System.out.println("Degite o email: ");
                    String emailBusca = entrada.nextLine();
                    
                    Usuario busca_email = dao.buscarPorEmail(emailBusca);

                    if(busca_email == null){
                       System.out.println("--------------------------------------");
                       System.out.println("Usuário não encontrado!");
                       System.out.println("--------------------------------------");
                    } else {
                       System.out.println("--------------------------------------");
                       System.out.println(busca_email);
                       System.out.println("--------------------------------------");
                    }
                    break;
                case 6:
                    System.out.println("Digite o id: ");
                    int idBusca = entrada.nextInt();
                    
                    Usuario busca_id = dao.buscarPorId(idBusca);
                    
                    if(busca_id == null){
                        System.out.println("--------------------------------------");
                        System.out.println("Usuário não encontrado");
                        System.out.println("--------------------------------------");
                    } else {
                        System.out.println("--------------------------------------");
                        System.out.println(busca_id);
                        System.out.println("--------------------------------------");
                    }
                    break;
                case 0:
                    System.out.println("--------------------------------------");
                    System.out.println("Sistema encerrado!");
                    System.out.println("--------------------------------------");
                    entrada.close();
                    return;
            }
            

            }
      }
   
    }

