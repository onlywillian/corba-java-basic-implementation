# CORBA + Java

Este projeto demonstra uma implementação **básica de comunicação cliente-servidor utilizando CORBA em Java**, com foco em entender a definição de interfaces via **IDL**, geração de stubs/skeletons e a interação entre cliente e servidor usando o ORB.

A aplicação expõe um serviço simples `Hello`, no qual o cliente realiza uma chamada remota ao servidor e recebe uma resposta.

---

## Estrutura do Projeto

```
corba/
├── java/
│   ├── HelloModule/          # Código gerado a partir do IDL
│   ├── hello.idl             # Definição da interface CORBA
│   ├── HelloClient.java      # Cliente CORBA
│   ├── HelloServer.java      # Servidor CORBA
│   ├── HelloImpl.java        # Implementação do serviço
│   ├── HelloClient.class
│   ├── HelloServer.class
│   ├── HelloImpl.class
│   └── HelloClient.class
└── README.md
```

### Descrição dos Arquivos Principais

- **hello.idl**
  Define a interface CORBA (`Hello`) e os métodos expostos remotamente.

- **HelloModule/**
  Pacote gerado automaticamente a partir do IDL, contendo stubs, skeletons e interfaces auxiliares.

- **HelloImpl.java**
  Implementação concreta da interface definida no IDL.

- **HelloServer.java**
  Inicializa o ORB, registra o serviço no _Naming Service_ e fica aguardando requisições.

- **HelloClient.java**
  Cliente que localiza o serviço via _Naming Service_ e invoca métodos remotos.

---

## Requisitos

- Java JDK **8.x**
- ORB padrão do Java (compatível com Java 8)

> ⚠️ A partir do Java 11, CORBA foi removido do JDK. Para versões mais recentes, é necessário utilizar ORBs externos como **JacORB** ou **GlassFish CORBA**.

---

## Gerando o Código a partir do IDL

Dentro do diretório `java/`, execute:

```bash
idlj -fall hello.idl
```

Isso irá gerar o diretório `HelloModule/` com os arquivos necessários para comunicação CORBA.

---

## Compilação

Compile todos os arquivos Java:

```bash
javac *.java HelloModule/*.java
```

---

## Executando o Projeto

### 1. Subir o Servidor

Em outro terminal:

```bash
java HelloServer
```

Saída esperada (exemplo):

```
Servidor CORBA pronto e aguardando requisições...
```

---

### 2. Executar o Cliente

Em um terceiro terminal:

```bash
java HelloClient
```

Saída esperada (exemplo):

```
Olá do CORBA!
```

---

## Fluxo de Funcionamento

1. O **IDL** define o contrato entre cliente e servidor.
2. O `idlj` gera os stubs e skeletons.
3. O **Servidor**:

   - Inicializa o ORB
   - Registra o objeto remoto no Naming Service
   - Aguarda chamadas remotas

4. O **Cliente**:

   - Inicializa o ORB
   - Localiza o serviço via Naming Service
   - Invoca métodos remotos como se fossem locais

5. O ORB gerencia toda a comunicação remota de forma transparente.

---

## Objetivo do Projeto

Este repositório tem caráter **didático**, servindo como referência mínima para:

- Entender a arquitetura CORBA
- Trabalhar com IDL
- Implementar cliente e servidor em Java
- Compreender chamadas remotas síncronas via ORB

---

## Referências

- CORBA Specification (OMG)
- Documentação Java CORBA (Java 8)
