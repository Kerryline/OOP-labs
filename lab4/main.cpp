#include "Matrix.h"

#include <iostream>
#include <cstdlib>
#include <ctime>

static void printLabeled(const char* label, const Matrix& m) {
    std::cout << label << "\n";
    m.print();
}

int main() {
    srand(static_cast<unsigned>(time(nullptr)));

    Matrix a(3, 4);
    a.fillRandom();
    printLabeled("Matrix a:", a);

    Matrix b = a;
    b.set(0, 0, 999);
    std::cout << "\n=== After b.set(0, 0, 999) ===\n";
    printLabeled("Matrix a:", a);
    printLabeled("Matrix b:", b);

    Matrix c(2, 2);
    c.set(0, 0, 7); c.set(0, 1, 7);
    c.set(1, 0, 7); c.set(1, 1, 7);
    std::cout << "\n=== BEFORE c = a ===\n";
    printLabeled("Matrix c:", c);

    c = a;
    std::cout << "\n=== AFTER c = a ===\n";
    printLabeled("Matrix c:", c);

    c.set(0, 0, 111);
    std::cout << "\n=== After c.set(0, 0, 111) ===\n";
    printLabeled("Matrix a:", a);
    printLabeled("Matrix c:", c);

    Matrix d, e;
    std::cout << "\n=== BEFORE d = e = a ===\n";
    printLabeled("Matrix d:", d);
    printLabeled("Matrix e:", e);

    d = e = a;
    std::cout << "\n=== AFTER d = e = a ===\n";
    printLabeled("Matrix d:", d);
    printLabeled("Matrix e:", e);

    a = a;
    std::cout << "\n=== After a = a ===\n";
    printLabeled("Matrix a:", a);

    return 0;
}