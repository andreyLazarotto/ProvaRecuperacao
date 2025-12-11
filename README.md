# Sistema de Cálculo de Frete – Projeto de Recuperação

Este projeto consiste em uma API REST desenvolvida em Java utilizando o framework Spring Boot.  
A aplicação permite o cálculo de diferentes tipos de frete, além de registrar automaticamente cada cálculo realizado em um arquivo de log.

O sistema também disponibiliza interface de documentação através do Swagger UI.

---

## 1. Descrição do Projeto

A aplicação realiza cálculos de frete com base em diferentes parâmetros, como distância e tipo de frete.  
Cada operação executada é registrada no arquivo `logs_frete.txt`, contendo data, hora, tipo de frete, distância e valor final.

O projeto está organizado em camadas (controller, service e util), seguindo boas práticas de desenvolvimento.

---

## 2. Funcionalidades

- Cálculo de frete por quilometragem.
- Cálculo de frete por peso.
- Cálculo de frete expresso.
- Registro automático de logs em arquivo texto.
- Disponibilização dos endpoints via Swagger UI.

---

## 3. Como executar o projeto

### 3.1 Pré-requisitos

- Java 17 ou superior  
- Maven instalado  
- IDE opcional (IntelliJ, Eclipse ou VSCode)

### 3.2 Executando via Maven

Dentro da pasta do projeto, execute:

```bash
mvn spring-boot:run
