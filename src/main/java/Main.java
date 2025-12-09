import config.Database;
import config.PasswordUtils;
import dao.UserDAO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database.initialize();
        
        UserDAO userDAO = new UserDAO();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== Demo de Autenticação Segura ===");
            System.out.println("1. Registrar Usuário");
            System.out.println("2. Fazer Login");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            
            String choice = scanner.nextLine();
            
            if (choice.equals("1")) {
                handleRegister(scanner, userDAO);
            } else if (choice.equals("2")) {
                handleLogin(scanner, userDAO);
            } else if (choice.equals("3")) {
                System.out.println("Encerrando...");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
    
    private static void handleRegister(Scanner scanner, UserDAO userDAO) {
        System.out.println("\n--- Cadastro ---");
        System.out.print("Digite o usuário: ");
        String username = scanner.nextLine();
        
        System.out.print("Digite a senha: ");
        String password = scanner.nextLine();

        System.out.println("[INFO] Gerando hash da senha...");
        String hash = PasswordUtils.hashPassword(password);
        System.out.println("[INFO] Hash gerado: " + hash);
        
        if (userDAO.registerUser(username, hash)) {
            System.out.println("Sucesso! Usuário cadastrado com segurança.");
        } else {
            System.out.println("Erro ao cadastrar. Talvez o usuário já exista.");
        }
    }
    
    private static void handleLogin(Scanner scanner, UserDAO userDAO) {
        System.out.println("\n--- Login ---");
        System.out.print("Usuário: ");
        String username = scanner.nextLine();
        
        System.out.print("Senha: ");
        String password = scanner.nextLine();

        String storedHash = userDAO.getPasswordHash(username);
        
        if (storedHash == null) {
            System.out.println("Falha: Usuário não encontrado.");
            return;
        }
        
        System.out.println("[INFO] Hash recuperado do banco: " + storedHash);

        boolean isValid = PasswordUtils.checkPassword(password, storedHash);
        
        if (isValid) {
            System.out.println("SUCESSO: Senha correta! Acesso permitido.");
        } else {
            System.out.println("FALHA: Senha incorreta.");
        }
    }
}