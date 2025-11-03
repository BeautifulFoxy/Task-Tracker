import entities.Database;
import entities.Task;
import entities.User;

import java.util.List;
import java.util.Scanner;

private static User loggedInUser = null;
private static final Scanner scanner = new Scanner(System.in);
void main() {
    Database.addUser("admin", "123");

    while (true) {
        if (loggedInUser == null) {
            showLoginMenu();
        } else {
            showTaskMenu();
        }
    }
}

private static void showLoginMenu() {
    System.out.println("\n--- TASK TRACKER ---");
    System.out.println("1. Login");
    System.out.println("2. Registrar novo usuário");
    System.out.println("3. Sair");
    System.out.print("Escolha uma opção: ");

    int choice = Integer.parseInt(scanner.nextLine());

    switch (choice) {
        case 1:
            handleLogin();
            break;
        case 2:
            handleRegister();
            break;
        case 3:
            System.out.println("Até logo!");
            System.exit(0);
            break;
        default:
            System.out.println("Opção inválida.");
    }
}

private static void handleLogin() {
    System.out.print("Usuário: ");
    String username = scanner.nextLine();
    System.out.print("Senha: ");
    String password = scanner.nextLine();

    User user = Database.getUserByUsername(username);

    if (user != null && user.checkPassword(password)) {
        loggedInUser = user;
        System.out.println("Login bem-sucedido! Bem-vindo, " + loggedInUser.getUsername() + ".");
    } else {
        System.out.println("Usuário ou senha inválidos.");
    }
}

private static void handleRegister() {
    System.out.print("Escolha um nome de usuário: ");
    String username = scanner.nextLine();
    System.out.print("Crie uma senha: ");
    String password = scanner.nextLine();

    User newUser = Database.addUser(username, password);
    if (newUser != null) {
        System.out.println("Usuário registrado com sucesso! Faça o login.");
    } else {
        System.out.println("Erro: Nome de usuário já existe.");
    }
}

private static void showTaskMenu() {
    System.out.println("\n--- Menu de Tarefas de " + loggedInUser.getUsername() + " ---");
    System.out.println("1. Listar minhas tarefas");
    System.out.println("2. Adicionar nova tarefa");
    System.out.println("3. Alterar status da tarefa (Feita/Não Feita)");
    System.out.println("4. Atualizar descrição da tarefa");
    System.out.println("5. Deletar tarefa");
    System.out.println("6. Logout");
    System.out.print("Escolha uma opção: ");

    int choice = 0;
    try {
        choice = Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Erro: Por favor, digite um número válido.");
        return;
    }
    switch (choice) {
        case 1:
            listUserTasks();
            break;
        case 2:
            addTask();
            break;
        case 3:
            toggleTaskStatus();
            break;
        case 4:
            updateTaskDescription();
            break;
        case 5:
            deleteTask();
            break;
        case 6:
            loggedInUser = null;
            break;
        default:
            System.out.println("Opção inválida.");
    }
}

private static void listUserTasks() {
    List<Task> tasks = Database.getTasksByUserId(loggedInUser.getId());
    if (tasks.isEmpty()) {
        System.out.println("Você ainda não tem tarefas.");
    } else {
        System.out.println("\n--- Suas Tarefas ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}

private static void addTask() {
    System.out.print("Digite a descrição da nova tarefa: ");
    String description = scanner.nextLine();
    Database.addTask(description, loggedInUser.getId());
    System.out.println("Tarefa adicionada com sucesso!");
}

private static void toggleTaskStatus() {
    listUserTasks();
    System.out.print("Digite o ID da tarefa para alterar o status: ");
    int taskId = Integer.parseInt(scanner.nextLine());

    Task task = Database.getTaskById(taskId);
    if (task != null && task.getUserId() == loggedInUser.getId()) {
        task.setDone(!task.isDone());
        System.out.println("Status da tarefa " + taskId + " alterado.");
    } else {
        System.out.println("ID de tarefa inválido ou não pertence a você.");
    }
}

private static void updateTaskDescription() {
    listUserTasks();
    System.out.print("Digite o ID da tarefa para atualizar: ");
    int taskId = Integer.parseInt(scanner.nextLine());

    Task task = Database.getTaskById(taskId);
    if (task != null && task.getUserId() == loggedInUser.getId()) {
        System.out.print("Digite a nova descrição: ");
        String newDescription = scanner.nextLine();
        task.setDescription(newDescription);
        System.out.println("Tarefa atualizada com sucesso.");
    } else {
        System.out.println("ID de tarefa inválido ou não pertence a você.");
    }
}

private static void deleteTask() {
    listUserTasks();
    System.out.print("Digite o ID da tarefa para deletar: ");
    int taskId = Integer.parseInt(scanner.nextLine());

    boolean deleted = Database.deleteTask(taskId, loggedInUser.getId());
    if (deleted) {
        System.out.println("Tarefa deletada com sucesso.");
    } else {
        System.out.println("ID de tarefa inválido ou não pertence a você.");
    }

}
