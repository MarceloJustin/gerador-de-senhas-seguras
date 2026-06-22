# Gerador de Senhas Seguras

![Java](https://img.shields.io/badge/Java-21-blue?logo=openjdk)
![JavaFX](https://img.shields.io/badge/JavaFX-21-green?logo=java)
![License](https://img.shields.io/badge/Licença-MIT-yellow)

## 📌 Sobre o Projeto

Aplicação desktop desenvolvida em Java com interface gráfica JavaFX que gera senhas aleatórias criptograficamente seguras. O usuário define o comprimento desejado e a senha é gerada instantaneamente a partir de um alfabeto amplo contendo letras, números e caracteres especiais.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **JavaFX** — interface gráfica desktop
- **`java.security.SecureRandom`** — geração criptograficamente segura
- **Eclipse IDE** — ambiente de desenvolvimento

## 🖥️ Interface

A janela (300×200 px) contém:

| Componente | Descrição |
|---|---|
| Campo "Tamanho da Senha" | Define o comprimento da senha (padrão: 8) |
| Botão "Gerar Senha" | Dispara a geração |
| Campo "Senha Gerada" | Exibe o resultado (somente leitura, estilo cyan sobre preto) |

## 🔑 Como a Geração Funciona

A classe `ProjetoGeradorDeSenhas` usa `SecureRandom` para sortear índices aleatórios sobre o alfabeto:

```
abcdefghijklmnopqrstuvwxyz
ABCDEFGHIJKLMNOPQRSTUVXWYZ
0123456789
!@#$%&*()_+-=[]|,./?><
```

Cada caractere da senha é sorteado de forma independente, garantindo distribuição uniforme e imprevisibilidade criptográfica.

## ▶️ Como Executar

### Pré-requisitos

- [Java 21+](https://adoptium.net/)
- [JavaFX SDK 21+](https://gluonhq.com/products/javafx/) — baixe e extraia em uma pasta local

### No Eclipse

1. Clone o repositório:
   ```bash
   git clone https://github.com/MarceloJustin/GeradorDeSenhasSeguras.git
   ```
2. Importe como projeto Java existente no Eclipse (`File > Import > Existing Projects into Workspace`).
3. Configure a User Library `JavaFX` apontando para os JARs do SDK baixado (`Window > Preferences > Java > Build Path > User Libraries`).
4. Execute `ProjetoGeradorDeSenhaGUI.java` como aplicação Java (adicione `--module-path <caminho-do-javafx>/lib --add-modules javafx.controls` nos VM Arguments se necessário).

## 👨‍💻 Autor

**Marcelo Justin**

[![GitHub](https://img.shields.io/badge/GitHub-MarceloJustin-black?logo=github)](https://github.com/MarceloJustin)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-marcelojustin-blue?logo=linkedin)](https://www.linkedin.com/in/marcelojustin)

## 📄 Licença

Este projeto está licenciado sob a [MIT License](LICENSE).
