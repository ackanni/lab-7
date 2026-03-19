package br.mackenzie.lab_7;

import br.mackenzie.lab7.dao.*;
import br.mackenzie.lab7.model.*;

import java.util.List;
import java.util.Scanner;

public class Lab7Application {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FuncionarioDAO fDAO = new FuncionarioDAO();
        CrachaDAO cDAO = new CrachaDAO();

        int opcao = 0;

        do {
            System.out.println("\n===== SISTEMA FUNCIONÁRIOS =====");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Atualizar funcionário");
            System.out.println("4 - Deletar funcionário");
            System.out.println("5 - Cadastrar crachá");
            System.out.println("6 - Listar crachás");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcao) {

                    // ✅ CREATE FUNCIONARIO
                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Cargo: ");
                        String cargo = sc.nextLine();

                        Funcionario f = new Funcionario();
                        f.setNome(nome);
                        f.setCargo(cargo);

                        fDAO.create(f);

                        System.out.println("Funcionário cadastrado!");
                        break;

                    // ✅ READ ALL FUNCIONARIO
                    case 2:
                        List<Funcionario> listaF = fDAO.readAll();

                        for (Funcionario func : listaF) {
                            System.out.println(
                                    func.getId() + " - " +
                                    func.getNome() + " - " +
                                    func.getCargo()
                            );
                        }
                        break;

                    // ✅ UPDATE FUNCIONARIO
                    case 3:
                        System.out.print("ID: ");
                        int idUpdate = sc.nextInt();
                        sc.nextLine();

                        Funcionario fUpdate = fDAO.read(idUpdate);

                        if (fUpdate != null) {
                            System.out.print("Novo nome: ");
                            fUpdate.setNome(sc.nextLine());

                            System.out.print("Novo cargo: ");
                            fUpdate.setCargo(sc.nextLine());

                            fDAO.update(fUpdate);

                            System.out.println("Atualizado!");
                        } else {
                            System.out.println("Funcionário não encontrado!");
                        }
                        break;

                    // ✅ DELETE FUNCIONARIO
                    case 4:
                        System.out.print("ID: ");
                        int idDelete = sc.nextInt();

                        fDAO.delete(idDelete);

                        System.out.println("Deletado!");
                        break;

                    // ✅ CREATE CRACHA
                    case 5:
                        System.out.print("ID do funcionário: ");
                        int funcionarioId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Código do crachá: ");
                        String codigo = sc.nextLine();

                        Cracha c = new Cracha();
                        c.setFuncionarioId(funcionarioId);
                        c.setCodigo(codigo);

                        cDAO.create(c);

                        System.out.println("Crachá cadastrado!");
                        break;

                    // ✅ READ ALL CRACHA
                    case 6:
                        List<Cracha> listaC = cDAO.readAll();

                        for (Cracha cra : listaC) {
                            System.out.println(
                                    cra.getId() +
                                    " - FuncionarioID: " +
                                    cra.getFuncionarioId() +
                                    " - Código: " +
                                    cra.getCodigo()
                            );
                        }
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}