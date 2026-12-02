# Week 1 self-assessment

Answer these before looking at the check points. These are prompts for a learner to complete; no learner responses are invented here.

## Outcome 1 — components

1. Define event, source, listener and handler. Give two examples of events and sources.
2. In the calculator, identify the source, event, listener and handler for pressing `+`.
3. Can one source have multiple listeners? Can one listener receive events from multiple sources? Explain with a system example.
4. Map one of the ATM, microwave, traffic signal, video game, elevator, smart home, online shop, social media or self-checkout examples in [Event map](event-map.md).

## Outcome 2 — paradigms

5. Explain who directs the next step in the procedural console example versus the Swing example.
6. What makes `CalculatorMath.calculate` function-like/pure compared with the GUI handler?
7. Give one task for which a procedural sequence is a good fit and one for which event-driven design is a good fit.
8. Explain why functional and event-driven techniques can coexist.

## Outcome 3 — queue and loop

9. Describe how an event reaches a handler through a queue and event loop.
10. What does FIFO mean in the provided teaching model?
11. What does the Swing EDT do, and what user-visible result can a long blocking handler cause?
12. Where does `NonBlockingWorkDemo` perform slow work, and where does it update the UI?

## Outcome 4 — real systems

13. Name at least five event-driven systems and map all four roles for one.
14. Why do interactive applications often use event-driven control flow?

## Suggested check points

A satisfactory answer should distinguish the occurrence (event) from its producer (source), the receiver (listener) from the responding code (handler), describe the program-controlled fixed sequence versus reactive dispatch, and explain that `CalculatorMath` returns a value without changing UI state. The module's queue model processes pending items FIFO one at a time; Swing's EDT dispatches GUI work, so blocking it delays interaction and painting. Appropriate examples include the ATM, microwave, traffic signal, game, elevator, smart-home controller, shop, social media and checkout mappings in `event-map.md`. These are reasoning criteria, not a score or certification.


For concise technical revision explanations, see the [learner completion guide](../../docs/learner-completion-guide.md). Personal observations and self-assessment responses must still be written by the learner.
