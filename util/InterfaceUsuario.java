package util;

import java.util.Scanner;

public class InterfaceUsuario {
    private Scanner scanner;
    
    public InterfaceUsuario() {
        this.scanner = new Scanner(System.in);
    }
    
    public double pedirValorImovel() {
        double valor;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o valor do imóvel: R$ ");
            try {
                valor = scanner.nextDouble();
                if (valor <= 0) {
                    System.out.println("Erro: O valor deve ser positivo. Tente novamente.");
                } else {
                    entradaValida = true;
                    return valor;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um valor numérico válido.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public int pedirPrazoFinanciamento() {
        int prazo;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o prazo do financiamento (em anos): ");
            try {
                prazo = scanner.nextInt();
                if (prazo <= 0) {
                    System.out.println("Erro: O prazo deve ser positivo. Tente novamente.");
                } else {
                    entradaValida = true;
                    return prazo;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro válido.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public double pedirTaxaJuros() {
        double taxa;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite a taxa de juros anual (%): ");
            try {
                taxa = scanner.nextDouble();
                if (taxa <= 0) {
                    System.out.println("Erro: A taxa de juros deve ser positiva. Tente novamente.");
                } else if (taxa > 100) {
                    System.out.println("Aviso: Taxa muito alta. Confirme se está correta.");
                    entradaValida = true;
                    return taxa;
                } else {
                    entradaValida = true;
                    return taxa;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um valor numérico válido.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public int mostrarMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Calcular um financiamento");
            System.out.println("2 - Calcular vários financiamentos");
            System.out.print("Escolha uma opção (1 ou 2): ");
            
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                if (opcao != 1 && opcao != 2) {
                    System.out.println("Erro: Escolha apenas 1 ou 2. Tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido.");
                scanner.nextLine();
                opcao = -1;
            }
        } while (opcao != 1 && opcao != 2);
        
        return opcao;
    }
    
    public int mostrarMenuTipoImovel() {
        int tipo;
        do {
            System.out.println("\n=== TIPO DE IMÓVEL ===");
            System.out.println("1 - Casa");
            System.out.println("2 - Apartamento");
            System.out.println("3 - Terreno");
            System.out.print("Escolha o tipo de imóvel (1, 2 ou 3): ");
            
            try {
                tipo = scanner.nextInt();
                scanner.nextLine();
                
                if (tipo < 1 || tipo > 3) {
                    System.out.println("Erro: Escolha apenas 1, 2 ou 3. Tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido.");
                scanner.nextLine();
                tipo = -1;
            }
        } while (tipo < 1 || tipo > 3);
        
        return tipo;
    }
    
    public int pedirQuantidadeFinanciamentos() {
        int quantidade;
        do {
            System.out.print("\nQuantos financiamentos deseja calcular? ");
            try {
                quantidade = scanner.nextInt();
                scanner.nextLine();
                
                if (quantidade <= 0) {
                    System.out.println("Erro: A quantidade deve ser positiva. Tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Erro: Digite um número válido.");
                scanner.nextLine();
                quantidade = -1;
            }
        } while (quantidade <= 0);
        
        return quantidade;
    }
    
    public double pedirAreaConstruida() {
        double area;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite a área construída (m²): ");
            try {
                area = scanner.nextDouble();
                if (area <= 0) {
                    System.out.println("Erro: A área construída deve ser maior que zero.");
                } else if (area > 10000) {
                    System.out.println("Aviso: Área muito grande. Confirme se está correta.");
                    entradaValida = true;
                    return area;
                } else {
                    entradaValida = true;
                    return area;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um valor numérico válido para a área construída.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public double pedirTamanhoTerreno() {
        double tamanho;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o tamanho do terreno (m²): ");
            try {
                tamanho = scanner.nextDouble();
                if (tamanho <= 0) {
                    System.out.println("Erro: O tamanho do terreno deve ser maior que zero.");
                } else if (tamanho > 50000) {
                    System.out.println("Aviso: Terreno muito grande. Confirme se está correto.");
                    entradaValida = true;
                    return tamanho;
                } else {
                    entradaValida = true;
                    return tamanho;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um valor numérico válido para o tamanho do terreno.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public int pedirVagasGaragem() {
        int vagas;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o número de vagas na garagem: ");
            try {
                vagas = scanner.nextInt();
                if (vagas < 0) {
                    System.out.println("Erro: O número de vagas deve ser zero ou maior.");
                } else if (vagas > 10) {
                    System.out.println("Aviso: Número muito alto de vagas. Confirme se está correto.");
                    entradaValida = true;
                    return vagas;
                } else {
                    entradaValida = true;
                    return vagas;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro válido para as vagas.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public int pedirNumeroAndar() {
        int andar;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o número do andar: ");
            try {
                andar = scanner.nextInt();
                if (andar < 0) {
                    System.out.println("Erro: O número do andar deve ser zero ou maior.");
                } else if (andar > 100) {
                    System.out.println("Aviso: Andar muito alto. Confirme se está correto.");
                    entradaValida = true;
                    return andar;
                } else {
                    entradaValida = true;
                    return andar;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro válido para o andar.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }
    
    public String pedirTipoZona() {
        String tipo;
        boolean entradaValida = false;
        
        do {
            System.out.print("Digite o tipo de zona (residencial/comercial): ");
            try {
                tipo = scanner.next().toLowerCase().trim();
                if (tipo.equals("residencial") || tipo.equals("comercial")) {
                    entradaValida = true;
                    return tipo;
                } else {
                    System.out.println("Erro: Digite 'residencial' ou 'comercial'.");
                }
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Erro: Entrada não encontrada. Tente novamente.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            } finally {
                if (!entradaValida) {
                    scanner.nextLine();
                }
            }
        } while (true);
    }

    public void fecharScanner() {
        scanner.close();
    }
}