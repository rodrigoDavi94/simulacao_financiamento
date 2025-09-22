package main;

import modelo.Financiamento;
import modelo.Casa;
import modelo.Apartamento;
import modelo.Terreno;
import util.InterfaceUsuario;
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InterfaceUsuario interfaceUsuario = new InterfaceUsuario();
        ArrayList<Financiamento> financiamentos = new ArrayList<>();
        
        System.out.println("=== Sistema de Simulação de Financiamento Imobiliário ===");
        
        int opcaoMenu = interfaceUsuario.mostrarMenuPrincipal();
        
        if (opcaoMenu == 1) {
            calcularUmFinanciamento(interfaceUsuario, financiamentos);
        } else {
            calcularVariosFinanciamentos(interfaceUsuario, financiamentos);
        }
        
        System.out.println("=== Resumo dos Financiamentos ===");
        double totalImoveis = 0;
        double totalFinanciamentos = 0;
        
        for (int i = 0; i < financiamentos.size(); i++) {
            Financiamento f = financiamentos.get(i);
            double valorImovelAtual = f.getValorImovel();
            double valorFinanciamento = f.calcularTotalPagamento();
            
            String tipo = "";
            if (f instanceof Casa) {
                tipo = "CASA";
            } else if (f instanceof Apartamento) {
                tipo = "APARTAMENTO";
            } else if (f instanceof Terreno) {
                tipo = "TERRENO";
            }
            
            System.out.printf("Financiamento %d (%s) – valor do imóvel: R$ %.2f, valor do financiamento: R$ %.2f.%n", 
                            i + 1, tipo, valorImovelAtual, valorFinanciamento);
            
            totalImoveis += valorImovelAtual;
            totalFinanciamentos += valorFinanciamento;
        }
        
        System.out.printf("%nTotal de todos os imóveis: R$ %.2f, total de todos os financiamentos: R$ %.2f.%n", 
                         totalImoveis, totalFinanciamentos);
        
        System.out.println("\n=== Salvando dados em arquivo de texto ===");
        String arquivoTexto = "financiamentos.txt";
        salvarDadosTexto(financiamentos, arquivoTexto);
        
        lerDadosTexto(arquivoTexto);
        
        System.out.println("\n=== Serializando ArrayList de financiamentos ===");
        String arquivoSerializado = "financiamentos.ser";
        serializarFinanciamentos(financiamentos, arquivoSerializado);
        
        deserializarFinanciamentos(arquivoSerializado);
        
        interfaceUsuario.fecharScanner();
    }
    
    private static void calcularUmFinanciamento(InterfaceUsuario interfaceUsuario, ArrayList<Financiamento> financiamentos) {
        System.out.println("\n=== Calculando um financiamento ===");
        
        int tipoImovel = interfaceUsuario.mostrarMenuTipoImovel();
        
        System.out.println("\n--- Dados do Financiamento ---");
        double valorImovel = interfaceUsuario.pedirValorImovel();
        int prazoFinanciamento = interfaceUsuario.pedirPrazoFinanciamento();
        double taxaJurosAnual = interfaceUsuario.pedirTaxaJuros();
        
        try {
            Financiamento financiamento = criarFinanciamento(tipoImovel, valorImovel, prazoFinanciamento, taxaJurosAnual, interfaceUsuario);
            financiamentos.add(financiamento);
            
            System.out.println();
            financiamento.mostrarDadosFinanciamento();
            
        } catch (RuntimeException e) {
            System.out.println("\n❌ ERRO: " + e.getMessage());
            System.out.println("O financiamento não pôde ser criado devido às condições especificadas.");
            System.out.println("Tente novamente com valores diferentes.");
        }
    }
    
    private static void calcularVariosFinanciamentos(InterfaceUsuario interfaceUsuario, ArrayList<Financiamento> financiamentos) {
        System.out.println("\n=== Calculando vários financiamentos ===");
        
        int quantidade = interfaceUsuario.pedirQuantidadeFinanciamentos();
        
        for (int i = 1; i <= quantidade; i++) {
            System.out.println("\n--- Financiamento " + i + " ---");
            
            int tipoImovel = interfaceUsuario.mostrarMenuTipoImovel();
            
            System.out.println("\n--- Dados do Financiamento " + i + " ---");
            double valorImovel = interfaceUsuario.pedirValorImovel();
            int prazoFinanciamento = interfaceUsuario.pedirPrazoFinanciamento();
            double taxaJurosAnual = interfaceUsuario.pedirTaxaJuros();
            
            try {
                Financiamento financiamento = criarFinanciamento(tipoImovel, valorImovel, prazoFinanciamento, taxaJurosAnual, interfaceUsuario);
                financiamentos.add(financiamento);
                System.out.println("Financiamento " + i + " adicionado com sucesso!");
                
            } catch (RuntimeException e) {
                System.out.println("\n❌ ERRO no Financiamento " + i + ": " + e.getMessage());
                System.out.println("Este financiamento não foi adicionado à lista.");
                System.out.println("Continuando com o próximo...\n");
            }
        }
    }
    
    private static Financiamento criarFinanciamento(int tipoImovel, double valorImovel, int prazoFinanciamento, double taxaJurosAnual, InterfaceUsuario interfaceUsuario) {
        switch (tipoImovel) {
            case 1:
                System.out.println("\n--- Dados específicos da Casa ---");
                double areaConstruida = interfaceUsuario.pedirAreaConstruida();
                double tamanhoTerreno = interfaceUsuario.pedirTamanhoTerreno();
                return new Casa(valorImovel, prazoFinanciamento, taxaJurosAnual, areaConstruida, tamanhoTerreno);
            case 2:
                System.out.println("\n--- Dados específicos do Apartamento ---");
                int vagasGaragem = interfaceUsuario.pedirVagasGaragem();
                int numeroAndar = interfaceUsuario.pedirNumeroAndar();
                return new Apartamento(valorImovel, prazoFinanciamento, taxaJurosAnual, vagasGaragem, numeroAndar);
            case 3:
                System.out.println("\n--- Dados específicos do Terreno ---");
                String tipoZona = interfaceUsuario.pedirTipoZona();
                return new Terreno(valorImovel, prazoFinanciamento, taxaJurosAnual, tipoZona);
            default:
                throw new IllegalArgumentException("Tipo de imóvel inválido: " + tipoImovel);
        }
    }
    
    private static void salvarDadosTexto(ArrayList<Financiamento> financiamentos, String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {
            writer.println("# Dados dos Financiamentos");
            writer.println("# Formato: TipoImovel|ValorImovel|ValorFinanciamento|TaxaJuros|PrazoFinanciamento|AtributosEspecificos");
            
            for (Financiamento f : financiamentos) {
                StringBuilder linha = new StringBuilder();
                
                if (f instanceof Casa) {
                    Casa casa = (Casa) f;
                    linha.append("CASA|")
                         .append(f.getValorImovel()).append("|")
                         .append(f.calcularTotalPagamento()).append("|")
                         .append(f.getTaxaJurosAnual()).append("|")
                         .append(f.getPrazoFinanciamento()).append("|")
                         .append("AreaConstruida:").append(casa.getAreaContruida())
                         .append(",TamanhoTerreno:").append(casa.getTamanhoTerreno());
                } else if (f instanceof Apartamento) {
                    Apartamento apt = (Apartamento) f;
                    linha.append("APARTAMENTO|")
                         .append(f.getValorImovel()).append("|")
                         .append(f.calcularTotalPagamento()).append("|")
                         .append(f.getTaxaJurosAnual()).append("|")
                         .append(f.getPrazoFinanciamento()).append("|")
                         .append("VagasGaragem:").append(apt.getVagasGaragem())
                         .append(",NumeroAndar:").append(apt.getNumeroAndar());
                } else if (f instanceof Terreno) {
                    Terreno terreno = (Terreno) f;
                    linha.append("TERRENO|")
                         .append(f.getValorImovel()).append("|")
                         .append(f.calcularTotalPagamento()).append("|")
                         .append(f.getTaxaJurosAnual()).append("|")
                         .append(f.getPrazoFinanciamento()).append("|")
                         .append("TipoZona:").append(terreno.getTipoZona());
                }
                
                writer.println(linha.toString());
            }
            
            System.out.println("✅ Dados salvos com sucesso no arquivo: " + nomeArquivo);
            
        } catch (IOException e) {
            System.err.println("❌ Erro ao salvar arquivo: " + e.getMessage());
        }
    }
    
    private static void lerDadosTexto(String nomeArquivo) {
        try (Scanner scanner = new Scanner(new File(nomeArquivo))) {
            System.out.println("\n=== Dados lidos do arquivo " + nomeArquivo + " ===");
            
            int contador = 0;
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                
                if (linha.startsWith("#") || linha.trim().isEmpty()) {
                    continue;
                }
                
                contador++;
                String[] dados = linha.split("\\|");
                
                if (dados.length >= 6) {
                    String tipo = dados[0];
                    double valorImovel = Double.parseDouble(dados[1]);
                    double valorFinanciamento = Double.parseDouble(dados[2]);
                    double taxaJuros = Double.parseDouble(dados[3]);
                    int prazo = Integer.parseInt(dados[4]);
                    String atributosEspecificos = dados[5];
                    
                    System.out.printf("Financiamento %d (%s):%n", contador, tipo);
                    System.out.printf("  - Valor do imóvel: R$ %.2f%n", valorImovel);
                    System.out.printf("  - Valor do financiamento: R$ %.2f%n", valorFinanciamento);
                    System.out.printf("  - Taxa de juros anual: %.2f%%%n", taxaJuros * 100);
                    System.out.printf("  - Prazo: %d anos%n", prazo);
                    System.out.printf("  - Atributos específicos: %s%n", atributosEspecificos);
                    System.out.println();
                }
            }
            
            if (contador == 0) {
                System.out.println("Nenhum financiamento encontrado no arquivo.");
            } else {
                System.out.printf("Total de %d financiamento(s) lido(s) com sucesso!%n", contador);
            }
            
        } catch (FileNotFoundException e) {
            System.err.println("❌ Arquivo não encontrado: " + nomeArquivo);
        } catch (Exception e) {
             System.err.println("❌ Erro ao ler arquivo: " + e.getMessage());
         }
     }
     
     private static void serializarFinanciamentos(ArrayList<Financiamento> financiamentos, String nomeArquivo) {
         try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
             oos.writeObject(financiamentos);
             System.out.println("✅ ArrayList de financiamentos serializado com sucesso no arquivo: " + nomeArquivo);
             System.out.printf("   Total de %d financiamento(s) serializado(s).%n", financiamentos.size());
             
         } catch (IOException e) {
             System.err.println("❌ Erro ao serializar financiamentos: " + e.getMessage());
         }
     }
     
     @SuppressWarnings("unchecked")
     private static void deserializarFinanciamentos(String nomeArquivo) {
         try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
             ArrayList<Financiamento> financiamentosLidos = (ArrayList<Financiamento>) ois.readObject();
             
             System.out.println("\n=== Dados deserializados do arquivo " + nomeArquivo + " ===");
             System.out.printf("Total de %d financiamento(s) deserializado(s) com sucesso!%n%n", financiamentosLidos.size());
             
             for (int i = 0; i < financiamentosLidos.size(); i++) {
                 Financiamento f = financiamentosLidos.get(i);
                 
                 String tipo = "";
                 String atributosEspecificos = "";
                 
                 if (f instanceof Casa) {
                     Casa casa = (Casa) f;
                     tipo = "CASA";
                     atributosEspecificos = String.format("Área construída: %.2f m², Tamanho terreno: %.2f m²", 
                                                        casa.getAreaContruida(), casa.getTamanhoTerreno());
                 } else if (f instanceof Apartamento) {
                     Apartamento apt = (Apartamento) f;
                     tipo = "APARTAMENTO";
                     atributosEspecificos = String.format("Vagas garagem: %d, Número andar: %d", 
                                                        apt.getVagasGaragem(), apt.getNumeroAndar());
                 } else if (f instanceof Terreno) {
                     Terreno terreno = (Terreno) f;
                     tipo = "TERRENO";
                     atributosEspecificos = String.format("Tipo de zona: %s", terreno.getTipoZona());
                 }
                 
                 System.out.printf("Financiamento %d (%s):%n", i + 1, tipo);
                 System.out.printf("  - Valor do imóvel: R$ %.2f%n", f.getValorImovel());
                 System.out.printf("  - Valor do financiamento: R$ %.2f%n", f.calcularTotalPagamento());
                 System.out.printf("  - Taxa de juros anual: %.2f%%%n", f.getTaxaJurosAnual() * 100);
                 System.out.printf("  - Prazo: %d anos%n", f.getPrazoFinanciamento());
                 System.out.printf("  - %s%n", atributosEspecificos);
                 System.out.println();
             }
             
         } catch (FileNotFoundException e) {
             System.err.println("❌ Arquivo serializado não encontrado: " + nomeArquivo);
         } catch (IOException e) {
             System.err.println("❌ Erro ao deserializar financiamentos: " + e.getMessage());
         } catch (ClassNotFoundException e) {
             System.err.println("❌ Classe não encontrada durante deserialização: " + e.getMessage());
         }
     }
}