//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Deseja logar como aluno ou professor? ");
        System.out.println("Digite 1 para aluno e 2 para professor: ");
        int log = sc.nextInt();

        if (log == 1) {
        //Para Alunos
            AlunoDAO dao = new AlunoDAO();

            while (true) {

                System.out.println("\n=== SISTEMA DE ALUNOS ===\n");

                // --- MENSAGEM DE SESSÃO ---
                if (AlunoSessao.getUsuarioLogado() != null) {
                    System.out.println("Olá " + AlunoSessao.getUsuarioLogado().getNome() + ", seja bem-vindo ao sistema escolar.\n");
                } else {
                    System.out.println("Usuário não logado.\n");
                }

                // --- MENU ---
                System.out.println("1) Cadastrar aluno");
                System.out.println("2) Listar alunos");
                System.out.println("3) Buscar por ID");
                System.out.println("4) Atualizar aluno");
                System.out.println("5) Deletar aluno");
                System.out.println("6) Login");
                System.out.println("7) Logout");
                System.out.println("0) Sair");
                System.out.print("\nEscolha: ");
                int op = sc.nextInt();
                sc.nextLine();

                // ---------------------------------------------------
                // BLOQUEIO DE OPÇÕES SE NÃO ESTIVER LOGADO
                // exceto Login (6) e Sair (0)
                // ---------------------------------------------------
                if (AlunoSessao.getUsuarioLogado() == null && !(op == 6 || op == 0)) {
                    System.out.println("\n⚠ Você precisa estar logado para acessar esta opção!");
                    System.out.println("Use a opção 6 para realizar login.");
                    System.out.println("\nPressione ENTER para continuar...");
                    sc.nextLine();
                    continue; // volta ao começo
                }

                switch (op) {

                    // 1 - CADASTRAR
                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Senha: ");
                        String senha = sc.nextLine();

                        Aluno novo = new Aluno(nome, email, senha);

                        if (dao.cadastrar(novo))
                            System.out.println("Cadastrado!");
                        else
                            System.out.println("Falha ao cadastrar.");

                        break;

                    // 2 - LISTAR
                    case 2:
                        System.out.println("\n--- LISTA DE ALUNOS ---");
                        for (Aluno a : dao.listar()) {
                            System.out.println(a.getId() + " | " + a.getNome() + " | " + a.getEmail());
                        }
                        break;

                    // 3 - BUSCAR POR ID
                    case 3:
                        System.out.print("ID: ");
                        int idBusca = sc.nextInt();

                        Aluno encontrado = dao.buscarPorId(idBusca);

                        if (encontrado != null)
                            System.out.println(encontrado.getId() + " - " + encontrado.getNome());
                        else
                            System.out.println("Não encontrado.");
                        break;

                    // 4 - ATUALIZAR
                    case 4:
                        System.out.print("ID: ");
                        int idUp = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Novo nome: ");
                        String nomeUp = sc.nextLine();

                        System.out.print("Novo email: ");
                        String emailUp = sc.nextLine();

                        System.out.print("Nova senha: ");
                        String senhaUp = sc.nextLine();

                        Aluno alt = new Aluno(idUp, nomeUp, emailUp, senhaUp);

                        if (dao.atualizar(alt))
                            System.out.println("Atualizado!");
                        else
                            System.out.println("Erro ao atualizar.");

                        break;

                    // 5 - DELETAR
                    case 5:
                        System.out.print("ID: ");
                        int idDel = sc.nextInt();

                        if (dao.deletar(idDel))
                            System.out.println("Deletado!");
                        else
                            System.out.println("Erro ao deletar.");
                        break;

                    // 6 - LOGIN
                    case 6:
                        System.out.print("Email: ");
                        String emailLog = sc.nextLine();

                        System.out.print("Senha: ");
                        String senhaLog = sc.nextLine();

                        Aluno logado = dao.login(emailLog, senhaLog);
                        if (logado != null) {
                            AlunoSessao.setUsuarioLogado(logado);
                            System.out.println("Login OK! Bem-vindo, " + logado.getNome());
                        } else {
                            System.out.println("Login inválido.");
                        }
                        break;

                    // 7 - LOGOUT
                    case 7:
                        if (AlunoSessao.getUsuarioLogado() != null) {
                            System.out.println("Logout realizado: " +
                                    AlunoSessao.getUsuarioLogado().getNome());
                            AlunoSessao.limpar();
                        } else {
                            System.out.println("Você não está logado.");
                        }
                        break;

                    // 0 - SAIR
                    case 0:
                        System.out.println("Encerrando...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

                System.out.println("\nPressione ENTER para continuar...");
                sc.nextLine();
            }
        // Para Professores
        } else if (log == 2) {
            ProfessorDAO ProfDAO = new ProfessorDAO();

            while (true) {

                System.out.println("\n=== SISTEMA DE PROFESSORES ===\n");

                // --- MENSAGEM DE SESSÃO ---
                if (ProfessorSessao.getUsuarioLogado() != null) {
                    System.out.println("Olá " + ProfessorSessao.getUsuarioLogado().getNome() + ", seja bem-vindo ao sistema escolar.\n");
                } else {
                    System.out.println("Usuário não logado.\n");
                }

                // --- MENU ---
                System.out.println("1) Cadastrar professor");
                System.out.println("2) Listar professores");
                System.out.println("3) Buscar por ID");
                System.out.println("4) Atualizar professor");
                System.out.println("5) Deletar professor");
                System.out.println("6) Login");
                System.out.println("7) Logout");
                System.out.println("0) Sair");
                System.out.print("\nEscolha: ");
                int op = sc.nextInt();
                sc.nextLine();

                // ---------------------------------------------------
                // BLOQUEIO DE OPÇÕES SE NÃO ESTIVER LOGADO
                // exceto Login (6) e Sair (0)
                // ---------------------------------------------------
                if (AlunoSessao.getUsuarioLogado() == null && !(op == 6 || op == 0)) {
                    System.out.println("\n⚠ Você precisa estar logado para acessar esta opção!");
                    System.out.println("Use a opção 6 para realizar login.");
                    System.out.println("\nPressione ENTER para continuar...");
                    sc.nextLine();
                    continue; // volta ao começo
                }

                switch (op) {

                    // 1 - CADASTRAR
                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Senha: ");
                        String senha = sc.nextLine();

                        System.out.print("Disciplina: ");
                        String disciplina = sc.nextLine();

                        Professor novo = new Professor(nome, email, senha, disciplina);

                        if (ProfDAO.cadastrar(novo))
                            System.out.println("Cadastrado!");
                        else
                            System.out.println("Falha ao cadastrar.");

                        break;

                    // 2 - LISTAR
                    case 2:
                        System.out.println("\n--- LISTA DE PROFESSORES ---");
                        for (Professor p : ProfDAO.listar()) {
                            System.out.println(p.getId() + " | " + p.getNome() + " | " + p.getEmail());
                        }
                        break;

                    // 3 - BUSCAR POR ID
                    case 3:
                        System.out.print("ID: ");
                        int idBusca = sc.nextInt();

                        Professor encontrado = ProfDAO.buscarPorId(idBusca);

                        if (encontrado != null)
                            System.out.println(encontrado.getId() + " - " + encontrado.getNome());
                        else
                            System.out.println("Não encontrado.");
                        break;

                    // 4 - ATUALIZAR
                    case 4:
                        System.out.print("ID: ");
                        int idUp = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Novo nome: ");
                        String nomeUp = sc.nextLine();

                        System.out.print("Novo email: ");
                        String emailUp = sc.nextLine();

                        System.out.print("Nova senha: ");
                        String senhaUp = sc.nextLine();

                        System.out.print("Nova disciplina: ");
                        String disciplinaUp = sc.nextLine();

                        Professor alt = new Professor(idUp, nomeUp, emailUp, senhaUp, disciplinaUp);

                        if (ProfDAO.atualizar(alt))
                            System.out.println("Atualizado!");
                        else
                            System.out.println("Erro ao atualizar.");

                        break;

                    // 5 - DELETAR
                    case 5:
                        System.out.print("ID: ");
                        int idDel = sc.nextInt();

                        if (ProfDAO.deletar(idDel))
                            System.out.println("Deletado!");
                        else
                            System.out.println("Erro ao deletar.");
                        break;

                    // 6 - LOGIN
                    case 6:
                        System.out.print("Email: ");
                        String emailLog = sc.nextLine();

                        System.out.print("Senha: ");
                        String senhaLog = sc.nextLine();

                        Professor logado = ProfDAO.login(emailLog, senhaLog);
                        if (logado != null) {
                            ProfessorSessao.setUsuarioLogado(logado);
                            System.out.println("Login OK! Bem-vindo, " + logado.getNome());
                        } else {
                            System.out.println("Login inválido.");
                        }
                        break;

                    // 7 - LOGOUT
                    case 7:
                        if (ProfessorSessao.getUsuarioLogado() != null) {
                            System.out.println("Logout realizado: " +
                                    ProfessorSessao.getUsuarioLogado().getNome());
                            ProfessorSessao.limpar();
                        } else {
                            System.out.println("Você não está logado.");
                        }
                        break;

                    // 0 - SAIR
                    case 0:
                        System.out.println("Encerrando...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

                System.out.println("\nPressione ENTER para continuar...");
                sc.nextLine();
            }
        }
    }
}