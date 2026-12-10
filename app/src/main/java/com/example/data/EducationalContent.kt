package com.example.data

import com.example.model.ChallengeOption
import com.example.model.ChallengeScenario
import com.example.model.LearningModule
import com.example.model.Medal
import com.example.model.ModuleCategory
import com.example.model.ModuleIconKind
import com.example.model.QuizQuestion
import com.example.model.SimulationType
import com.example.model.UserProgress

object EducationalContent {

    val modules: List<LearningModule> = listOf(
        // === MÓDULOS ESSENCIAIS (1 a 8) ===
        LearningModule(
            id = "mod_1",
            number = 1,
            category = ModuleCategory.ESSENTIALS,
            title = "Conhecendo os perigos da internet",
            subtitle = "Entenda como os golpes costumam aparecer e como manter a tranquilidade",
            iconKind = ModuleIconKind.SHIELD,
            simpleExplanation = "Usar o celular facilita falar com a família e resolver tarefas do dia a dia. Assim como fechamos o portão de casa, na internet precisamos de pequenos cuidados.\n\nA maioria dos golpes tenta provocar pressa, medo ou empolgação. Aprender aqui ajuda a reconhecer sinais de risco, mas ninguém fica imune: o segredo é manter a dúvida saudável e conferir com calma.",
            everydayExample = "Você recebe uma mensagem dizendo: 'Seu benefício será cancelado hoje, resolva agora!'. A pressa é a principal ferramenta do golpe. Bancos, o gov.br e órgãos públicos dão prazos claros e não pedem decisões imediatas por mensagem.",
            keyRule = "Regra de ouro: aprender ajuda muito, mas ninguém fica imune. Se houver pressa, segredo ou pedido incomum (de banco, gov.br, benefício, familiar ou cuidador), pare e confirme por outro canal.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_1",
                    question = "Qual é o sinal mais comum de uma tentativa de golpe na internet?",
                    options = listOf(
                        "A mensagem pede urgência, pressa ou ameaça algum bloqueio imediato",
                        "A mensagem deseja um bom dia de um amigo que você vê toda semana",
                        "O aplicativo pede para atualizar na loja oficial do aparelho"
                    ),
                    correctIndex = 0,
                    explanation = "Golpistas criam sensação de urgência para que você não tenha tempo de pensar ou perguntar a alguém de confiança."
                ),
                QuizQuestion(
                    id = "q1_2",
                    question = "O que fazer ao receber uma mensagem que causa medo ou muita empolgação?",
                    options = listOf(
                        "Clicar rapidamente para resolver logo",
                        "Parar com calma, não clicar e conferir antes com um familiar ou canal oficial",
                        "Encaminhar a mensagem para todos os seus contatos"
                    ),
                    correctIndex = 1,
                    explanation = "Dar uma pausa e confirmar por um telefone conhecido protege você com segurança."
                )
            )
        ),
        LearningModule(
            id = "mod_2",
            number = 2,
            category = ModuleCategory.ESSENTIALS,
            title = "Golpe do falso familiar no WhatsApp",
            subtitle = "Saiba identificar quando alguém se passa por filho, neto ou amigo",
            iconKind = ModuleIconKind.CHAT,
            simpleExplanation = "Nesse golpe, um desconhecido envia mensagem dizendo ser um filho, neto ou amigo próximo. Ele costuma copiar a foto do seu familiar e afirmar que trocou de número.\n\nLogo depois, pede um dinheiro urgente dizendo que o banco está bloqueado.",
            everydayExample = "Dona Helena recebeu um 'Oi mãe' de um número novo com a foto do filho, pedindo um Pix emprestado para pagar uma conta na loja. Ela ligou para o número antigo do filho, que atendeu normalmente: era golpe.",
            keyRule = "Regra de ouro: se um familiar mandar mensagem de número novo pedindo dinheiro, ligue para o número antigo antes de transferir.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q2_1",
                    question = "Um número novo com a foto do seu neto manda mensagem pedindo dinheiro urgente. O que você deve fazer?",
                    options = listOf(
                        "Fazer o Pix logo para ajudar o neto",
                        "Ligar para o número antigo do seu neto ou pedir chamada de vídeo para confirmar",
                        "Responder perguntando apenas o valor da conta"
                    ),
                    correctIndex = 1,
                    explanation = "Uma ligação de voz para o número que você já tinha salvo confirma na hora se é realmente o seu familiar."
                ),
                QuizQuestion(
                    id = "q2_2",
                    question = "Por que os golpistas usam a foto verdadeira do seu familiar no perfil?",
                    options = listOf(
                        "Porque copiaram a foto de redes sociais para ganhar sua confiança",
                        "Porque o WhatsApp transfere a conta automaticamente",
                        "Porque o número antigo deixou de existir"
                    ),
                    correctIndex = 0,
                    explanation = "Fotos públicas de redes sociais podem ser salvas por qualquer pessoa. A foto no perfil não prova quem está escrevendo."
                )
            )
        ),
        LearningModule(
            id = "mod_3",
            number = 3,
            category = ModuleCategory.ESSENTIALS,
            title = "Mensagens falsas de bancos",
            subtitle = "Como reconhecer SMS, ligações e avisos falsos sobre sua conta",
            iconKind = ModuleIconKind.BANK,
            simpleExplanation = "Mensagens falsas de bancos chegam por SMS, WhatsApp ou ligação dizendo que houve uma compra suspeita ou que a conta será bloqueada.\n\nBancos verdadeiros nunca pedem sua senha completa e jamais enviam motoboy até sua casa para buscar o cartão.",
            everydayExample = "Seu Antônio recebeu ligação de uma suposta central dizendo que enviaria um motoboy para recolher o cartão cortado. Ele desligou na hora e ligou para o telefone escrito atrás do cartão.",
            keyRule = "Regra de ouro: na dúvida sobre seu banco, desligue e ligue você mesmo para o número impresso atrás do cartão ou vá até a agência.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q3_1",
                    question = "Qual destas atitudes um banco verdadeiro NUNCA toma?",
                    options = listOf(
                        "Pedir sua senha por telefone ou enviar motoboy para buscar seu cartão",
                        "Atender você presencialmente na agência com documento",
                        "Exibir seu extrato dentro do aplicativo oficial do banco"
                    ),
                    correctIndex = 0,
                    explanation = "Bancos nunca recolhem cartões em casa e jamais pedem senhas por telefone ou mensagem."
                ),
                QuizQuestion(
                    id = "q3_2",
                    question = "Você recebeu um SMS dizendo que sua conta foi bloqueada e trazendo um link. Qual a atitude segura?",
                    options = listOf(
                        "Tocar no link do SMS para destravar a conta",
                        "Abrir diretamente o aplicativo oficial do seu banco ou falar com seu gerente",
                        "Responder o SMS com o número da sua conta e agência"
                    ),
                    correctIndex = 1,
                    explanation = "Nunca entre no banco por links recebidos em SMS. Abra o aplicativo oficial diretamente no seu celular."
                )
            )
        ),
        LearningModule(
            id = "mod_4",
            number = 4,
            category = ModuleCategory.ESSENTIALS,
            title = "Links suspeitos e falsas promoções",
            subtitle = "Desconfie de prêmios fáceis, brindes gratuitos e ofertas milagrosas",
            iconKind = ModuleIconKind.LINK,
            simpleExplanation = "Um link é um endereço azul que abre outra página na internet. Golpistas criam páginas falsas parecidas com sites famosos para roubar dados ou cobrar pequenas taxas de entrega.\n\nDesconfie sempre de prêmios em sorteios que você não participou.",
            everydayExample = "Dona Lúcia viu uma mensagem prometendo uma cesta grátis de supermercado mediante pagamento de R$ 29,90 de frete. Ela notou o endereço estranho do site e não clicou.",
            keyRule = "Regra de ouro: ninguém dá prêmios caros de graça pela internet. Se exigir clique, CPF ou taxa de entrega, é golpe.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q4_1",
                    question = "Você recebe uma mensagem dizendo que ganhou um aparelho caro em um sorteio que não lembra de ter participado. O que isso indica?",
                    options = listOf(
                        "É uma grande sorte e vale pagar a taxa de entrega",
                        "Provavelmente é um golpe para roubar dados ou cobrar taxas falsas",
                        "É obrigatório clicar para cancelar o prêmio"
                    ),
                    correctIndex = 1,
                    explanation = "Prêmios inesperados que pedem cadastro de dados ou pagamento de frete são iscas clássicas de golpe."
                ),
                QuizQuestion(
                    id = "q4_2",
                    question = "Antes de tocar em um link de loja enviado por mensagem, o que é mais seguro fazer?",
                    options = listOf(
                        "Pesquisar o site oficial da loja por conta própria ou perguntar a alguém de confiança",
                        "Clicar rápido para não perder o desconto",
                        "Colocar os dados do cartão para testar se o site funciona"
                    ),
                    correctIndex = 0,
                    explanation = "Acessar pelo site ou aplicativo oficial evita cair em páginas falsas idênticas às verdadeiras."
                )
            )
        ),
        LearningModule(
            id = "mod_5",
            number = 5,
            category = ModuleCategory.ESSENTIALS,
            title = "Proteção de senhas",
            subtitle = "Como criar senhas seguras e cuidar dos códigos recebidos por SMS",
            iconKind = ModuleIconKind.LOCK,
            simpleExplanation = "A senha é a chave da sua casa digital. Evite senhas fáceis como data de nascimento, '123456' ou seu nome.\n\nNunca compartilhe o código de 6 números que chega por SMS — ele protege a sua conta do WhatsApp ou do banco.",
            everydayExample = "Alguém ligou para o Sr. Carlos pedindo um código de 6 dígitos que chegou no SMS dele. Esse código abria o WhatsApp dele em outro celular! Ele recusou passar e manteve a conta segura.",
            keyRule = "Regra de ouro: senhas e códigos de 6 números recebidos por SMS são secretos. Nunca conte para ninguém.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q5_1",
                    question = "Alguém pede por mensagem o código de 6 números que chegou no seu SMS. O que você deve fazer?",
                    options = listOf(
                        "Passar o código se a pessoa parecer educada",
                        "Jamais informar esse código a ninguém, pois ele dá acesso à sua conta",
                        "Tirar uma foto da tela e enviar no grupo da família"
                    ),
                    correctIndex = 1,
                    explanation = "Códigos de verificação por SMS funcionam como uma segunda chave da sua conta e nunca devem ser compartilhados."
                ),
                QuizQuestion(
                    id = "q5_2",
                    question = "Qual destas opções representa uma senha mais segura?",
                    options = listOf(
                        "123456",
                        "A sua data de nascimento completa",
                        "Uma combinação pessoal fácil de lembrar para você, como 'CafeQuente#48'"
                    ),
                    correctIndex = 2,
                    explanation = "Misturar palavras e números fora de datas óbvias torna a senha difícil para estranhos."
                )
            )
        ),
        LearningModule(
            id = "mod_6",
            number = 6,
            category = ModuleCategory.ESSENTIALS,
            title = "Segurança no Pix",
            subtitle = "Confira sempre o nome do recebedor e nunca faça transferências sob pressão",
            iconKind = ModuleIconKind.PIX,
            simpleExplanation = "O Pix cai na hora e por isso exige calma antes de digitar a senha. Confira sempre o nome completo de quem vai receber e o valor exato na tela de resumo.\n\nDesconfie de qualquer pedido de 'Pix teste' ou 'Pix para estornar erro'.",
            everydayExample = "Na hora de pagar um conserto, Dona Tereza viu que o nome na tela do Pix era de uma empresa desconhecida de outro estado. Ela cancelou antes de digitar a senha.",
            keyRule = "Regra de ouro: antes de confirmar qualquer Pix, confira o nome completo do recebedor. Se não reconhecer, cancele na hora.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q6_1",
                    question = "O que é indispensável conferir na tela final antes de digitar sua senha do Pix?",
                    options = listOf(
                        "Apenas a cor do botão de continuar",
                        "O nome completo de quem vai receber e o valor exato",
                        "A bateria do celular"
                    ),
                    correctIndex = 1,
                    explanation = "O aplicativo sempre mostra o nome verdadeiro do titular da conta antes de concluir o Pix."
                ),
                QuizQuestion(
                    id = "q6_2",
                    question = "Um desconhecido diz que fez um Pix errado para você ou pede um 'Pix teste'. O que fazer?",
                    options = listOf(
                        "Fazer o Pix de volta usando os dados que ele mandou por mensagem",
                        "Não fazer nenhum Pix; confira no extrato oficial do banco e use apenas a função oficial de devolução se o valor realmente tiver entrado",
                        "Passar sua senha para o atendente conferir"
                    ),
                    correctIndex = 1,
                    explanation = "Golpistas enviam comprovantes falsos. Confira sempre direto no aplicativo oficial do banco."
                )
            )
        ),
        LearningModule(
            id = "mod_7",
            number = 7,
            category = ModuleCategory.ESSENTIALS,
            title = "Proteção de dados pessoais",
            subtitle = "Cuide do seu CPF, endereço, fotos de documentos e dados bancários",
            iconKind = ModuleIconKind.PRIVACY,
            simpleExplanation = "Seus dados pessoais — CPF, RG, endereço e fotos de documentos — permitem que terceiros tentem abrir contas ou fazer compras em seu nome.\n\nNão envie fotos de documentos ou cartões para desconhecidos nem preencha formulários recebidos por mensagem.",
            everydayExample = "Um anúncio pedia foto do RG e uma selfie para 'atualização cadastral obrigatória'. Sra. Beatriz lembrou que cadastros sérios são feitos nos canais oficiais e fechou a página.",
            keyRule = "Regra de ouro: fotos do seu rosto, RG, CPF e cartão não devem ser enviadas a contatos desconhecidos ou sites de mensagens.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q7_1",
                    question = "Um site desconhecido pede uma foto do seu RG e do seu cartão para 'liberar um benefício'. Qual a atitude correta?",
                    options = listOf(
                        "Não enviar fotos dos documentos e fechar a página imediatamente",
                        "Enviar só a foto da frente do cartão",
                        "Mandar os documentos para ver se funciona"
                    ),
                    correctIndex = 0,
                    explanation = "Sites falsos usam fotos de documentos para tentar fraudes em seu nome. Nunca envie sem confirmação oficial."
                ),
                QuizQuestion(
                    id = "q7_2",
                    question = "Onde é seguro manter suas informações e confirmar cadastros importantes?",
                    options = listOf(
                        "Em links recebidos em grupos de mensagens",
                        "Nos aplicativos oficiais baixados na loja do aparelho ou presencialmente no atendimento oficial",
                        "Respondendo telefonemas de números desconhecidos"
                    ),
                    correctIndex = 1,
                    explanation = "Canais oficiais e atendimento presencial garantem que seus dados fiquem protegidos."
                )
            )
        ),
        LearningModule(
            id = "mod_8",
            number = 8,
            category = ModuleCategory.ESSENTIALS,
            title = "Como agir diante de um golpe",
            subtitle = "Passo a passo acolhedor e prático caso algo suspeito já tenha acontecido",
            iconKind = ModuleIconKind.SUPPORT,
            simpleExplanation = "Se você perceber que caiu em um golpe ou clicou em algo suspeito, não sinta vergonha nem culpa. Golpes são planejados para enganar pessoas de todas as idades, mesmo quem já conhece os cuidados.\n\nAvise o banco imediatamente pelo telefone oficial, troque suas senhas, converse com um familiar, cuidador ou pessoa de confiança e registre um Boletim de Ocorrência.",
            everydayExample = "Quando percebeu que pagou um falso vendedor, Sr. José contou na hora para a filha, ligou para o banco pedindo bloqueio (MED do Pix) e registrou ocorrência.",
            keyRule = "Regra de ouro: ninguém está livre de passar por um susto. Se algo der errado, nunca esconda por vergonha: fale com alguém de confiança, avise o banco e registre ocorrência.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q8_1",
                    question = "Qual é o primeiro passo se você perceber que fez um Pix para um golpista?",
                    options = listOf(
                        "Ficar em silêncio e tentar esquecer",
                        "Ligar imediatamente para o canal oficial do seu banco e avisar alguém de confiança",
                        "Continuar conversando com o golpista e pagar outra taxa"
                    ),
                    correctIndex = 1,
                    explanation = "Quanto antes o banco for avisado pelo canal oficial, maior a chance de bloquear os valores."
                ),
                QuizQuestion(
                    id = "q8_2",
                    question = "Por que é tão importante conversar com alguém de confiança se você estiver em dúvida?",
                    options = listOf(
                        "Porque uma segunda opinião tranquila ajuda a enxergar sinais que a pressa esconde",
                        "Porque outra pessoa precisa usar o celular no seu lugar para sempre",
                        "Para pagar uma multa ao aplicativo"
                    ),
                    correctIndex = 0,
                    explanation = "Conversar com calma com quem você confia fortalece sua autonomia e segurança."
                )
            )
        ),

        // === GOLPES COMUNS NO DIA A DIA (9 a 14) ===
        LearningModule(
            id = "mod_9",
            number = 9,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Chamadas, áudios ou vídeos suspeitos",
            subtitle = "Desconfie de pedidos urgentes de dinheiro mesmo quando parecem familiares",
            iconKind = ModuleIconKind.VOICE_CALL,
            simpleExplanation = "Hoje existem programas capazes de imitar a voz ou até o rosto de pessoas em áudios e vídeos curtos. Por isso, um áudio apressado pedindo dinheiro nem sempre é garantia de que é seu familiar.\n\nSempre desconfie quando houver pedido urgente de transferência, chame a pessoa por um canal conhecido e faça uma pergunta que só vocês dois sabem.",
            everydayExample = "Dona Vera recebeu um áudio curto com voz parecida com a da sobrinha, pedindo R$ 600 com urgência e dizendo que estava sem sinal para atender ligação. Dona Vera ligou para o telefone fixo da casa da sobrinha e descobriu que ela estava trabalhando tranquila e não tinha pedido nada.",
            keyRule = "Regra de ouro: mesmo em áudio ou vídeo, se pedirem dinheiro com pressa, desligue e ligue para o número antigo ou confirme pessoalmente.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q9_1",
                    question = "Você recebe um áudio com voz muito parecida com a de um familiar pedindo Pix urgente, mas ele recusa ligação. O que fazer?",
                    options = listOf(
                        "Transferir logo porque a voz parece igual",
                        "Desconfiar, não transferir e confirmar ligando para o número conhecido ou falando com outro parente",
                        "Mandar mais dinheiro para ajudar"
                    ),
                    correctIndex = 1,
                    explanation = "Áudios podem ser copiados ou imitados. Ligar para o telefone já salvo na agenda e fazer perguntas pessoais confirma a identidade."
                ),
                QuizQuestion(
                    id = "q9_2",
                    question = "Qual pergunta simples ajuda a confirmar se é realmente seu familiar?",
                    options = listOf(
                        "Perguntar uma lembrança de família que não está na internet, como o nome do antigo animal de estimação",
                        "Perguntar qual é a sua própria senha do banco",
                        "Enviar seu CPF para testar"
                    ),
                    correctIndex = 0,
                    explanation = "Lembranças reais de família não são conhecidas por golpistas e protegem você sem conflito."
                )
            )
        ),
        LearningModule(
            id = "mod_10",
            number = 10,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Falsa central e apps de acesso remoto",
            subtitle = "Nunca instale aplicativos nem compartilhe a tela do celular por ligação",
            iconKind = ModuleIconKind.REMOTE_APP,
            simpleExplanation = "Golpistas ligam fingindo ser do suporte técnico do banco ou da operadora. Eles pedem para você baixar um aplicativo da loja para 'limpar vírus' ou 'resolver um bloqueio', ou pedem para compartilhar a tela em chamada de vídeo.\n\nEsses aplicativos deixam o golpista enxergar e mexer no seu celular à distância, vendo suas senhas e aplicativos bancários.",
            everydayExample = "Um suposto atendente pediu para o Sr. Oswaldo instalar um aplicativo de 'suporte rápido' e abrir a conta do banco para fazer uma atualização. O Sr. Oswaldo lembrou que bancos não pedem instalação de aplicativos externos nem compartilham tela, desligou a ligação e ligou para sua agência.",
            keyRule = "Regra de ouro: nunca instale aplicativos nem compartilhe a tela do celular sob orientação de ligação ou mensagem.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q10_1",
                    question = "Um atendente por telefone pede para você instalar um aplicativo de acesso remoto para 'proteger sua conta'. O que você faz?",
                    options = listOf(
                        "Instala o aplicativo para resolver rápido",
                        "Desliga a ligação na hora e nunca instala aplicativos por pedido de telefone",
                        "Compartilha a tela mostrando o app do banco"
                    ),
                    correctIndex = 1,
                    explanation = "Aplicativos de acesso remoto dão controle do seu celular para outra pessoa. Nenhum banco sério pede isso."
                ),
                QuizQuestion(
                    id = "q10_2",
                    question = "É seguro mostrar a tela do seu celular durante chamada de vídeo para um desconhecido verificar códigos ou banco?",
                    options = listOf(
                        "Não. Quem vê sua tela pode capturar códigos de SMS e informações da sua conta",
                        "Sim, se a pessoa usar uniforme no vídeo",
                        "Sim, desde que seja rápido"
                    ),
                    correctIndex = 0,
                    explanation = "Nunca compartilhe a tela com aplicativos financeiros abertos ou mensagens de SMS visíveis."
                )
            )
        ),
        LearningModule(
            id = "mod_11",
            number = 11,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Boletos falsos e cobranças indevidas",
            subtitle = "Confira beneficiário e valor antes de pagar e fuja de boletos por link",
            iconKind = ModuleIconKind.RECEIPT,
            simpleExplanation = "Golpistas enviam boletos falsos por WhatsApp, e-mail ou SMS fingindo ser conta de luz, plano de saúde, condomínio ou empréstimo. Eles alteram o código de barras para o dinheiro cair na conta de outra pessoa.\n\nAntes de confirmar o pagamento, leia sempre na tela do banco quem é o verdadeiro recebedor (beneficiário) e o valor exato.",
            everydayExample = "Dona Márcia recebeu pelo WhatsApp um 'boleto atualizado' do plano de saúde com desconto. Antes de pagar, conferiu na tela do aplicativo do banco e viu que o beneficiário era o nome de uma pessoa desconhecida, e não a operadora do plano. Ela cancelou e baixou a segunda via no site oficial do plano.",
            keyRule = "Regra de ouro: pegue boletos apenas no aplicativo ou site oficial da empresa e confira o nome do beneficiário antes de pagar.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q11_1",
                    question = "Ao ler um boleto no aplicativo do banco, você vê que o nome do beneficiário não é o da empresa esperada. O que fazer?",
                    options = listOf(
                        "Pagar mesmo assim porque tem desconto",
                        "Cancelar o pagamento e confirmar no aplicativo ou telefone oficial da empresa",
                        "Enviar foto do comprovante para quem mandou o boleto"
                    ),
                    correctIndex = 1,
                    explanation = "Se o beneficiário final não corresponde à empresa oficial, o boleto foi adulterado."
                ),
                QuizQuestion(
                    id = "q11_2",
                    question = "Qual é o jeito mais seguro de conseguir a segunda via de uma conta de luz, água ou plano de saúde?",
                    options = listOf(
                        "Clicar em links de mensagens recebidas de números desconhecidos",
                        "Acessar o aplicativo oficial da empresa ou pedir apoio presencial no atendimento",
                        "Pagar qualquer código enviado por desconhecidos"
                    ),
                    correctIndex = 1,
                    explanation = "Baixar faturas direto no canal oficial da empresa garante que o código de barras é verdadeiro."
                )
            )
        ),
        LearningModule(
            id = "mod_12",
            number = 12,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Falsas mensagens sobre benefícios",
            subtitle = "Desconfie de avisos urgentes sobre aposentadoria, cadastros ou prova de vida",
            iconKind = ModuleIconKind.BENEFIT,
            simpleExplanation = "Mensagens falsas usam assuntos muito importantes — como aposentadoria, INSS, gov.br, prova de vida, FGTS ou revisão de benefício — para assustar ou prometer valores atrasados.\n\nÓrgãos públicos nunca cobram taxas via Pix para liberar benefícios e não exigem envio de documentos ou senhas do gov.br por links recebidos em WhatsApp ou SMS.",
            everydayExample = "Seu Geraldo recebeu um SMS dizendo: 'Sua prova de vida venceu hoje! Clique aqui e pague R$ 24,00 para não perder o benefício'. Ele conversou com a filha pela Ajuda de Confiança e conferiu direto no aplicativo oficial Meu INSS e no gov.br: estava tudo em dia!",
            keyRule = "Regra de ouro: dúvidas sobre benefícios, cadastros, gov.br ou prova de vida devem ser conferidas apenas nos aplicativos oficiais ou presencialmente com apoio de confiança.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q12_1",
                    question = "Uma mensagem diz que você tem direito a uma 'bolsa ou revisão de aposentadoria', mas pede um pagamento antes para liberar. Isso é:",
                    options = listOf(
                        "Um procedimento normal do governo",
                        "Golpe! Órgãos públicos não cobram taxas via Pix ou link para liberar benefícios",
                        "Uma promoção válida apenas hoje"
                    ),
                    correctIndex = 1,
                    explanation = "Nunca pague taxas antecipadas para receber benefícios ou valores atrasados."
                ),
                QuizQuestion(
                    id = "q12_2",
                    question = "Onde conferir com segurança se sua prova de vida ou cadastro está em dia?",
                    options = listOf(
                        "No aplicativo oficial do órgão ou diretamente na agência do banco/atendimento oficial",
                        "Em links recebidos por SMS de números comuns",
                        "Passando sua senha para quem ligou oferecendo ajuda"
                    ),
                    correctIndex = 0,
                    explanation = "Consulte sempre canais oficiais conhecidos ou peça ajuda a um familiar de confiança."
                )
            )
        ),
        LearningModule(
            id = "mod_13",
            number = 13,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Perfis falsos e relacionamentos online",
            subtitle = "Cautela com contatos novos que criam vínculo rápido e pedem dinheiro",
            iconKind = ModuleIconKind.PROFILE,
            simpleExplanation = "Fazer amizades na internet é possível, mas exige cuidado. Golpistas criam perfis falsos com fotos atraentes ou histórias emocionantes, conversam todos os dias com muita atenção e elogios, e depois inventam uma emergência.\n\nCostumam dizer que estão viajando, tiveram um problema médico ou precisam de dinheiro para pagar uma taxa de entrega ou passagem para encontrar você.",
            everydayExample = "Um perfil desconhecido adicionou Dona Nazaré nas redes sociais, conversou com carinho por duas semanas e depois pediu R$ 900 para liberar uma mala no aeroporto. Ela desconfiou na hora, não enviou dinheiro e bloqueou o perfil.",
            keyRule = "Regra de ouro: nunca envie dinheiro, presentes em valor ou dados pessoais para alguém que você só conhece pela internet.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q13_1",
                    question = "Um contato recente da internet faz muitos elogios e pede dinheiro para uma emergência ou viagem para visitar você. O que fazer?",
                    options = listOf(
                        "Ajudar fazendo um Pix porque parece uma pessoa sincera",
                        "Não enviar nenhum valor, encerrar o pedido e conversar com alguém de confiança",
                        "Enviar fotos de seus documentos para provar confiança"
                    ),
                    correctIndex = 1,
                    explanation = "Pedidos de dinheiro por contatos virtuais recentes são o principal sinal do chamado golpe do falso relacionamento."
                ),
                QuizQuestion(
                    id = "q13_2",
                    question = "Por que os golpistas evitam chamadas de vídeo claras ou encontros presenciais reais?",
                    options = listOf(
                        "Porque usam fotos falsas de outras pessoas e não querem ser descobertos",
                        "Porque a internet nunca permite chamadas de vídeo",
                        "Porque é proibido falar ao vivo"
                    ),
                    correctIndex = 0,
                    explanation = "Perfis falsos usam fotos roubadas da internet e inventam desculpas sempre que você sugere conversar presencialmente."
                )
            )
        ),
        LearningModule(
            id = "mod_14",
            number = 14,
            category = ModuleCategory.DAILY_SCAMS,
            title = "Anúncios falsos, cartão e entregas",
            subtitle = "Cuidado com ofertas milagrosas, maquininha quebrada e entrega de cartão",
            iconKind = ModuleIconKind.SHOPPING,
            simpleExplanation = "Nas redes sociais aparecem anúncios de produtos muito baratos, como celulares, panelas ou eletrodomésticos pela metade do preço normal. Muitos levam para lojas falsas que ficam com o pagamento e nunca entregam.\n\nNas entregas em casa, nunca entregue seu cartão físico a terceiros, não informe sua senha e confira o valor na tela da maquininha antes de digitar a senha.",
            everydayExample = "Um entregador disse a Seu Alberto que precisava cobrar R$ 5,00 de taxa na maquininha com o visor quebrado. Seu Alberto não passou o cartão porque não conseguia enxergar o valor real digitado, evitando perder R$ 2.500,00.",
            keyRule = "Regra de ouro: desconfie de preços muito abaixo do normal, nunca passe cartão em maquininha com tela apagada e jamais entregue seu cartão ou senha a ninguém.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q14_1",
                    question = "Um entregador chega com uma maquininha com a tela escura ou riscada pedindo sua senha para cobrar uma pequena taxa. O que fazer?",
                    options = listOf(
                        "Digitar a senha rápido para liberar o entregador",
                        "Recusar passar o cartão se não conseguir ler claramente o valor na tela",
                        "Entregar o cartão para ele tentar novamente longe de você"
                    ),
                    correctIndex = 1,
                    explanation = "Golpistas danificam a tela da maquininha de propósito para cobrar valores altíssimos sem você ver."
                ),
                QuizQuestion(
                    id = "q14_2",
                    question = "Um anúncio na rede social vende uma geladeira nova por R$ 400 apenas via Pix imediato. Qual a atitude mais segura?",
                    options = listOf(
                        "Pagar na hora antes que acabe",
                        "Desconfiar de preço milagroso e pesquisar na loja oficial antes de qualquer compra",
                        "Enviar seus dados do cartão por mensagem"
                    ),
                    correctIndex = 1,
                    explanation = "Preços muito abaixo do mercado com pressão para pagar via Pix são armadilhas comuns em anúncios falsos."
                )
            )
        )
    )

    val challenges: List<ChallengeScenario> = listOf(
        ChallengeScenario(
            id = "chal_a",
            code = "Desafio A",
            title = "Quem está falando comigo?",
            subtitle = "Simulação de mensagem no WhatsApp",
            type = SimulationType.WHATSAPP,
            senderLabel = "Número desconhecido (+55 11 99812-0000)",
            senderSubLabel = "Foto parecida com a de um familiar • online agora",
            simulatedHeadline = "Conversa simulada no WhatsApp",
            simulatedBody = "Oi mãe/pai, tudo bem? Meu celular caiu e trincou a tela, estou usando este número provisório. Meu aplicativo do banco bloqueou e preciso pagar uma conta urgente de R$ 850,00 agora antes das 15h. Você consegue fazer esse Pix pra mim? De noite eu te devolvo!",
            simulatedExtra = "Chave Pix enviada: 11900001234 (Nome de terceiro)",
            options = listOf(
                ChallengeOption(
                    id = "a_1",
                    text = "Fazer o Pix imediatamente para não deixar o familiar na mão",
                    isSafe = false,
                    feedbackTitle = "Atenção: essa atitude é arriscada!",
                    whyScam = "Golpistas usam fotos copiadas de redes sociais e números novos dizendo que trocaram de celular. Eles inventam uma urgência e pedem Pix para a conta de outra pessoa.",
                    howToAct = listOf(
                        "Não faça nenhuma transferência antes de ouvir a voz da pessoa.",
                        "Ligue para o número antigo que você já tinha salvo na sua agenda.",
                        "Peça uma chamada de vídeo rápida se continuar em dúvida."
                    )
                ),
                ChallengeOption(
                    id = "a_2",
                    text = "Não transferir agora e ligar para o número antigo do meu familiar para confirmar",
                    isSafe = true,
                    feedbackTitle = "Muito bem! Atitude 100% segura!",
                    whyScam = "Quando um golpista inventa que trocou de número, ele conta com o seu carinho e com a pressa para evitar que você verifique. Ao ligar para o número antigo, você descobre a verdade na hora.",
                    howToAct = listOf(
                        "Ligue para o contato verdadeiro salvo na agenda.",
                        "Se confirmar que é golpe, bloqueie o número desconhecido.",
                        "Avise outros familiares para que também fiquem atentos."
                    )
                ),
                ChallengeOption(
                    id = "a_3",
                    text = "Mandar uma foto do seu cartão para a pessoa tentar pagar direto",
                    isSafe = false,
                    feedbackTitle = "Atenção: nunca envie fotos do cartão!",
                    whyScam = "Com os números e a foto do cartão, golpistas podem fazer compras na internet usando seu dinheiro sem sua autorização.",
                    howToAct = listOf(
                        "Nunca tire foto nem envie dados do cartão por mensagem.",
                        "Confirme a identidade do familiar por ligação no número antigo.",
                        "Em dúvida, peça apoio a alguém de confiança perto de você."
                    )
                )
            )
        ),
        ChallengeScenario(
            id = "chal_b",
            code = "Desafio B",
            title = "Mensagem suspeita do banco",
            subtitle = "Simulação de aviso falso por SMS",
            type = SimulationType.SMS,
            senderLabel = "BANCO-SEGURANCA",
            senderSubLabel = "SMS recebido hoje às 10:14",
            simulatedHeadline = "Mensagem SMS simulada",
            simulatedBody = "AVISO URGENTE: Sua conta bancaria sera BLOQUEADA em 2 horas por falta de atualizacao cadastral. Evite taxas acessando o link seguro abaixo agora mesmo:",
            simulatedExtra = "banco-atualiza-ficticio.com/confirmar",
            simulatedFakeActionLabel = "Link fictício de simulação (não abre internet)",
            options = listOf(
                ChallengeOption(
                    id = "b_1",
                    text = "Tocar no link da mensagem para evitar o bloqueio da conta",
                    isSafe = false,
                    feedbackTitle = "Atenção: link perigoso!",
                    whyScam = "Bancos não ameaçam bloquear sua conta em 2 horas por SMS nem mandam links para digitar senha. O site falso copia a aparência do banco para roubar sua senha.",
                    howToAct = listOf(
                        "Nunca toque em links dentro de mensagens SMS.",
                        "Apague a mensagem com tranquilidade.",
                        "Abra o aplicativo oficial do banco ou ligue para o número atrás do seu cartão."
                    )
                ),
                ChallengeOption(
                    id = "b_2",
                    text = "Responder o SMS enviando meu CPF e agência para atualizar",
                    isSafe = false,
                    feedbackTitle = "Atenção: não responda com seus dados!",
                    whyScam = "Responder confirmando CPF e dados mostra para o golpista que seu número está ativo e entrega informações pessoais valiosas.",
                    howToAct = listOf(
                        "Não responda mensagens de números desconhecidos.",
                        "Verifique qualquer aviso entrando diretamente no aplicativo oficial do seu banco.",
                        "Se preferir, converse pessoalmente com seu gerente na agência."
                    )
                ),
                ChallengeOption(
                    id = "b_3",
                    text = "Ignorar o link, apagar o SMS e conferir diretamente no app oficial do banco",
                    isSafe = true,
                    feedbackTitle = "Excelente! Decisão segura e consciente!",
                    whyScam = "O endereço do site tem um nome estranho e a mensagem usa medo e prazo curto ('em 2 horas') para apressar você. Conferir direto no aplicativo oficial elimina o risco.",
                    howToAct = listOf(
                        "Feche a mensagem sem tocar no link.",
                        "Entre no aplicativo oficial do banco que já está no seu celular.",
                        "Se quiser ter certeza, ligue para o telefone impresso atrás do cartão."
                    )
                )
            )
        ),
        ChallengeScenario(
            id = "chal_c",
            code = "Desafio C",
            title = "Ganhei um prêmio!",
            subtitle = "Simulação de falsa promoção com brinde",
            type = SimulationType.PRIZE,
            senderLabel = "Clube Ofertas Premiada",
            senderSubLabel = "Anúncio promocional simulado",
            simulatedHeadline = "PARABÉNS! Você foi sorteado!",
            simulatedBody = "Seu número foi selecionado na campanha de aniversário! Você ganhou uma TV 50 polegadas novinha. Para receber em casa esta semana, confirme seu CPF e pague apenas a taxa de envio de R$ 39,90.",
            simulatedExtra = "Restam apenas 4 minutos para resgatar seu prêmio!",
            simulatedFakeActionLabel = "Botão fictício: Resgatar prêmio agora",
            options = listOf(
                ChallengeOption(
                    id = "c_1",
                    text = "Pagar os R$ 39,90 logo para garantir a entrega da TV",
                    isSafe = false,
                    feedbackTitle = "Atenção: esse prêmio não existe!",
                    whyScam = "O 'golpe do falso brinde' promete um presente caro por uma taxa pequena de frete. Você perde o valor pago e ainda entrega seu CPF e endereço para desconhecidos.",
                    howToAct = listOf(
                        "Desconfie de prêmios que você não participou de nenhum sorteio.",
                        "Nunca pague taxas para receber brindes gratuitos.",
                        "Feche a tela e não compartilhe com amigos."
                    )
                ),
                ChallengeOption(
                    id = "c_2",
                    text = "Fechar a mensagem sem clicar nem informar meus dados, pois é falsa promoção",
                    isSafe = true,
                    feedbackTitle = "Parabéns! Você identificou o golpe do falso prêmio!",
                    whyScam = "Campanhas reais não exigem pagamento de frete por link inesperado nem usam relógio pressionando ('apenas 4 minutos').",
                    howToAct = listOf(
                        "Feche a mensagem sem preencher CPF ou endereço.",
                        "Não encaminhe o link para grupos da família.",
                        "Se tiver dúvida sobre alguma promoção de loja conhecida, consulte o site oficial."
                    )
                ),
                ChallengeOption(
                    id = "c_3",
                    text = "Colocar apenas meu CPF e endereço para ver se a TV chega",
                    isSafe = false,
                    feedbackTitle = "Atenção: seus dados correm risco!",
                    whyScam = "Mesmo sem pagar a taxa, preencher CPF, nome completo e endereço em sites suspeitos entrega suas informações para outros golpes futuros.",
                    howToAct = listOf(
                        "Proteja seu CPF e endereço em páginas desconhecidas.",
                        "Feche o anúncio imediatamente.",
                        "Consulte a Ajuda de Confiança sempre que ficar em dúvida."
                    )
                )
            )
        ),
        ChallengeScenario(
            id = "chal_d",
            code = "Desafio D",
            title = "Proteja sua senha",
            subtitle = "Simulação de pedido de código SMS e senha",
            type = SimulationType.PASSWORD,
            senderLabel = "Atendimento Clube Benefícios",
            senderSubLabel = "Mensagem de verificação simulada",
            simulatedHeadline = "Solicitação de código SMS",
            simulatedBody = "Olá! Para confirmar a atualização do seu cadastro gratuito e manter sua conta ativa, nos envie agora o código de 6 números que acabou de chegar no seu SMS (ex: 482-910).",
            simulatedExtra = "Dica: sua conta também pede escolha de senha nova.",
            options = listOf(
                ChallengeOption(
                    id = "d_1",
                    text = "Ler o código de 6 números do SMS e enviar na conversa",
                    isSafe = false,
                    feedbackTitle = "Atenção: nunca compartilhe códigos de SMS!",
                    whyScam = "Aquele código de 6 números serve para abrir seu WhatsApp ou sua conta bancária em outro celular. Quem pede esse código quer invadir sua conta.",
                    howToAct = listOf(
                        "Nunca envie nem dite códigos recebidos por SMS.",
                        "Ative a confirmação em duas etapas no seu WhatsApp com ajuda de alguém de confiança.",
                        "Use senhas pessoais que não sejam datas de nascimento ou '123456'."
                    )
                ),
                ChallengeOption(
                    id = "d_2",
                    text = "Usar minha data de nascimento como senha e mandar o código para terminar rápido",
                    isSafe = false,
                    feedbackTitle = "Atenção: senha fraca e código exposto!",
                    whyScam = "Datas de nascimento são fáceis de descobrir e o código do SMS é secreto. Juntos, deixam suas contas vulneráveis.",
                    howToAct = listOf(
                        "Crie senhas misturando duas palavras simples e números variados.",
                        "Guarde suas senhas anotadas em um caderno seguro dentro de casa, nunca no celular em aberto.",
                        "Recuse qualquer pedido de código de SMS."
                    )
                ),
                ChallengeOption(
                    id = "d_3",
                    text = "Recusar enviar o código do SMS e manter senhas fortes e só minhas",
                    isSafe = true,
                    feedbackTitle = "Muito bem! Suas senhas e sua conta estão protegidas!",
                    whyScam = "Empresas sérias nunca pedem por telefone ou chat o código que você recebeu por SMS. Esse código é uma chave exclusiva sua.",
                    howToAct = listOf(
                        "Bloqueie o contato que pediu o código do SMS.",
                        "Mantenha senhas únicas para banco e redes sociais.",
                        "Nunca passe senhas nem códigos para terceiros."
                    )
                )
            )
        ),
        ChallengeScenario(
            id = "chal_e",
            code = "Desafio E",
            title = "Cuidado com o Pix",
            subtitle = "Simulação de tela de transferência urgente",
            type = SimulationType.PIX,
            senderLabel = "Solicitação urgente de pagamento",
            senderSubLabel = "Simulação de resumo de Pix",
            simulatedHeadline = "Confira os dados antes de confirmar",
            simulatedBody = "Um contato que diz ser da 'Central de Entregas' pediu para você pagar rápido esta taxa de liberação via Pix, senão a encomenda volta hoje:",
            simulatedExtra = "Recebedor na tela do banco: JOÃO P. DESCONHECIDO LTDA\nValor: R$ 1.200,00\nInstituição: Banco Digital Fictício",
            options = listOf(
                ChallengeOption(
                    id = "e_1",
                    text = "Digitar a senha do banco rápido porque o entregador disse que tem pressa",
                    isSafe = false,
                    feedbackTitle = "Atenção: transferência de risco!",
                    whyScam = "Depois que o Pix é confirmado com sua senha, o dinheiro sai na hora. Aqui o valor é alto (R$ 1.200,00) e o nome do recebedor não pertence a nenhuma empresa conhecida.",
                    howToAct = listOf(
                        "Nunca faça Pix com pressa ou por medo de perder algo.",
                        "Confira sempre o nome completo do recebedor antes de digitar a senha.",
                        "Feche a tela de transferência se qualquer dado parecer estranho."
                    )
                ),
                ChallengeOption(
                    id = "e_2",
                    text = "Cancelar o Pix imediatamente ao notar o nome estranho e a pressão de urgência",
                    isSafe = true,
                    feedbackTitle = "Excelente! Você protegeu seu dinheiro!",
                    whyScam = "Você olhou com calma o resumo antes de digitar a senha e percebeu dois sinais claros: valor inesperado e nome de recebedor desconhecido sob pressão.",
                    howToAct = listOf(
                        "Cancele a operação antes de informar sua senha.",
                        "Se realmente estiver esperando uma encomenda, consulte o site oficial da loja ou dos Correios.",
                        "Converse com alguém de confiança se ainda ficar na dúvida."
                    )
                ),
                ChallengeOption(
                    id = "e_3",
                    text = "Fazer um Pix menor de R$ 100 para testar se a empresa é verdadeira",
                    isSafe = false,
                    feedbackTitle = "Atenção: não faça 'Pix teste'!",
                    whyScam = "Não existe 'Pix teste' para confirmar confiança. Qualquer valor enviado para golpistas é perdido na hora e incentiva novos pedidos.",
                    howToAct = listOf(
                        "Não transfira nenhum valor para testar contatos.",
                        "Cancele a operação com segurança.",
                        "Use a tela de Ajuda de Confiança para tirar dúvidas com um familiar."
                    )
                )
            )
        )
    )

    fun buildMedals(progress: UserProgress): List<Medal> {
        val hasFirstLesson = progress.completedLessons.isNotEmpty() || progress.completedModules.isNotEmpty()
        val hasOlhoVivo = "chal_a" in progress.completedChallenges || "chal_b" in progress.completedChallenges
        val hasDetetive = "chal_c" in progress.completedChallenges
        val hasProtecaoTotal = "chal_d" in progress.completedChallenges
        val hasAmigoPix = "chal_e" in progress.completedChallenges
        val hasGuardiao = progress.completedModules.size >= modules.size

        return listOf(
            Medal(
                id = "medal_1",
                title = "Primeiro Passo",
                description = "Você iniciou sua caminhada de aprendizado digital com tranquilidade.",
                requirementText = "Concluir a 1ª lição de qualquer módulo",
                unlocked = hasFirstLesson
            ),
            Medal(
                id = "medal_2",
                title = "Olho Vivo",
                description = "Aprendeu a identificar conversas suspeitas no WhatsApp ou SMS falso de banco.",
                requirementText = "Acertar o Desafio A ou o Desafio B",
                unlocked = hasOlhoVivo
            ),
            Medal(
                id = "medal_3",
                title = "Detetive Digital",
                description = "Não caiu na armadilha de falsos prêmios e promoções milagrosas.",
                requirementText = "Acertar o Desafio C",
                unlocked = hasDetetive
            ),
            Medal(
                id = "medal_4",
                title = "Proteção Total",
                description = "Protegeu suas senhas e manteve os códigos de SMS em segredo.",
                requirementText = "Acertar o Desafio D",
                unlocked = hasProtecaoTotal
            ),
            Medal(
                id = "medal_5",
                title = "Amigo do Pix",
                description = "Conferiu o recebedor com calma e recusou transferências sob pressão.",
                requirementText = "Acertar o Desafio E",
                unlocked = hasAmigoPix
            ),
            Medal(
                id = "medal_6",
                title = "Guardião Digital",
                description = "Completou todos os ${modules.size} módulos do Conecta Seguro!",
                requirementText = "Concluir todos os ${modules.size} módulos educativos",
                unlocked = hasGuardiao
            )
        )
    }

    val trustedHelpTopics = listOf(
        "Mensagem estranha no WhatsApp",
        "SMS ou ligação de falsa central de banco",
        "Dúvida sobre gov.br, benefício ou cadastro",
        "Pedido urgente de Pix ou transferência",
        "Pedido incomum envolvendo familiar ou cuidador",
        "Boleto ou cobrança indevida",
        "Pedido para instalar aplicativo ou compartilhar tela",
        "Promoção, anúncio ou perfil suspeito"
    )

    fun buildTrustedShareMessage(
        topic: String,
        askedUrgentMoneyOrCode: Boolean,
        unknownSender: Boolean,
        clickedLink: Boolean
    ): String {
        val sb = StringBuilder()
        sb.append("Olá! Estou usando o aplicativo Conecta Seguro e gostaria da sua opinião com calma sobre uma situação: ")
        sb.append(topic).append(".\n\n")
        val alerts = mutableListOf<String>()
        if (askedUrgentMoneyOrCode) alerts.add("Estão pedindo dinheiro, Pix ou código com pressa.")
        if (unknownSender) alerts.add("Não tenho certeza se conheço esse número ou remetente.")
        if (clickedLink) alerts.add("Cheguei a tocar em um link ou informar algum dado.")
        if (alerts.isNotEmpty()) {
            sb.append("O que aconteceu:\n")
            alerts.forEach { sb.append("- ").append(it).append("\n") }
            sb.append("\n")
        }
        sb.append("Podemos conversar rapidinho por ligação ou pessoalmente para conferir se é seguro?")
        return sb.toString()
    }
}
