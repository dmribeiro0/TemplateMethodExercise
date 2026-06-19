# Template Method Pattern Exercise
Desenvolvido durante a disciplina de Projeto Orientado a Objetos na Universidade Federal de São Paulo (UNIFESP), este exercício implementa o padrão de design **Template Method** para demonstrar como diferentes estratégias de comparação podem ser aplicadas a um algoritmo de ordenação comum, sem alterar sua estrutura fundamental.

## Overview
This exercise demonstrates the **Template Method** design pattern, a behavioral pattern that defines the skeleton of an algorithm in a base class while allowing subclasses to override specific steps without changing the algorithm's structure.

## Implementation Details
- **`Sort`**: An abstract base class that implements the bubble sort algorithm as a template method. The `sort()` method defines the complete sorting algorithm structure, while delegating the comparison logic to the abstract `compare()` method.
- **`SortByLastLetter`**: A concrete implementation that sorts strings based on their last character.
- **`SortBySize`**: A concrete implementation that sorts strings by length first, then alphabetically for equal lengths.
- **`Main`**: Demonstrates both sorting strategies on an array of names, showing how the same algorithm structure can be reused with different comparison criteria.

## Key Concept
The Template Method pattern separates the algorithm structure (bubble sort) from its variable parts (comparison logic), allowing different comparison strategies to be plugged in through inheritance.
