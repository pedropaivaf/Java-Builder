# Laudos de Vistoria Imobiliária

Projeto da faculdade sobre o padrão **Builder**. A ideia foi aplicar o padrão num contexto real: geração de laudos técnicos de vistoria para diferentes tipos de imóvel (apartamento, casa e comercial).

O `Vistoriador` funciona como o diretor — ele chama os passos na ordem certa sem precisar saber nada das regras de cada tipo de imóvel. Cada builder concreto cuida da sua lógica: valor por m², condição da estrutura, parecer final.

## O que tem aqui

- `LaudoVistoria` — o objeto final que representa o laudo completo
- `LaudoVistoriaBuilder` — classe abstrata com os passos de construção
- `LaudoApartamentoBuilder`, `LaudoCasaBuilder`, `LaudoComercialBuilder` — implementações concretas
- `Vistoriador` — orquestra tudo e oferece laudo completo ou preliminar

## Como rodar

```bash
mvn test
```

45 testes, todos passando.
