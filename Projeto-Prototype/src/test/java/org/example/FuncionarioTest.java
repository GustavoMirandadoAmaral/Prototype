package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        Funcionario funcionario = new Funcionario(123, "Funcionário Original", new Funcao("Desenvolvedor", "Júnior"), "Juiz de Fora");

        Funcionario funcionarioClone = funcionario.clone();
        funcionarioClone.setId(456);
        funcionarioClone.setNome("Funcionário Clonado");
        funcionarioClone.getFuncao().setNivel("Senior");

        assertEquals("Funcionário{ID: 123, nome: 'Funcionário Original', função: Função{nome: 'Desenvolvedor', nível de senioridade: 'Júnior'}, local de nascimento: 'Juiz de Fora'}", funcionario.toString());
        assertEquals("Funcionário{ID: 456, nome: 'Funcionário Clonado', função: Função{nome: 'Desenvolvedor', nível de senioridade: 'Senior'}, local de nascimento: 'Juiz de Fora'}", funcionarioClone.toString());
    }
}