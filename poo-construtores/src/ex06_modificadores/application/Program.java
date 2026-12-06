package ex06_modificadores.application;

import ex06_modificadores.pacote1.ClasseA;
import ex06_modificadores.pacote1.ClasseB;
import ex06_modificadores.pacote2.ClasseC;
import ex06_modificadores.pacote2.ClasseD;

/**
 * Exemplo 6 - Modificadores de acesso.
 *
 * | Modificador | Classe | Pacote | Subclasse (outro pacote) | Todos |
 * |-------------|--------|--------|--------------------------|-------|
 * | private     |   S    |   N    |            N             |   N   |
 * | (nada)      |   S    |   S    |            N             |   N   |
 * | protected   |   S    |   S    |            S             |   N   |
 * | public      |   S    |   S    |            S             |   S   |
 *
 * Descomente as linhas marcadas com ERRO nas classes para ver o compilador reclamar.
 */
public class Program {

    public static void main(String[] args) {

        ClasseA a = new ClasseA();

        a.mostrarTudo();
        new ClasseB().mostrar(a);
        new ClasseC().mostrar();
        new ClasseD().mostrar(a);

        // Esta classe (Program) está no pacote "application": só enxerga o public
        System.out.println("Program (outro pacote):   " + a.publico);
    }
}
