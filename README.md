# dio-api-reconhecimento-fala

🚀 API de Reconhecimento de Fala com Spring Boot
Este projeto foi desenvolvido como parte do desafio da DIO (Digital Innovation One) em parceria com a NTT DATA. A API tem como objetivo receber arquivos de áudio e realizar a transcrição utilizando inteligência artificial.

🛠️ Tecnologias Utilizadas
Java 17 (LTS)

Spring Boot 3

Spring AI (Integração com OpenAI)

Maven (Gerenciador de dependências)

📋 O que foi desenvolvido
Endpoint REST: Criado o caminho /api/audio/transcrever que aceita requisições do tipo POST.

Configuração de Ambiente: Setup completo do JDK 17 e variáveis de ambiente (JAVA_HOME).

Integração com IA: Configuração das chaves de API no arquivo application.properties para comunicação com os modelos da OpenAI.

✅ Demonstração de Funcionamento
1. Servidor Iniciado com Sucesso
O log abaixo demonstra o Spring Boot rodando perfeitamente após a configuração das dependências e da chave de API.

<img width="1917" height="1034" alt="{3E6C2D39-82AF-4D30-BF24-50967BE79482}" src="https://github.com/user-attachments/assets/919509bd-8766-48cd-a1a3-6b17793e8288" />

Log de inicialização do Spring Boot confirmando que o servidor está rodando na porta 8080.

2. Validação do Endpoint (Status 405)
Ao acessar a URL via navegador, recebemos o erro 405 Method Not Allowed. Isso comprova que a rota existe e está protegida, aguardando especificamente um envio de arquivo via POST.

<img width="1681" height="864" alt="local" src="https://github.com/user-attachments/assets/1a359e62-1233-4326-967f-0a24d99146da" />

🔧 Desafios Superados durante o Lab
Versão do Java: Ajuste do projeto para rodar no JDK 17, garantindo compatibilidade com o Spring Boot 3.

Segurança: Gestão de API Keys e configuração de pacotes (package names) para evitar erros de compilação.

API REST desenvolvida com Spring Boot 3 e Spring AI para transcrição de áudio utilizando o modelo Whisper da OpenAI. 🎙️🤖
