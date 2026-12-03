# Polynomial Project (`LinkedList` & `ListIterator`)

In this project, you will build a symbolic polynomial representation backed by Java's `LinkedList<Term>` and `ListIterator<Term>`. Rather than walking raw node references manually, you will practice traversing, updating, and building collections using iterators and clean object-oriented design.

---

## 1. Project Overview

You will implement three classes:
* **`Term`**: Represents a single term with a `coefficient` (`double`) and a `power` (`int`), along with addition of like terms and string formatting.
* **`Polynomial`**: Wraps a `LinkedList<Term>` and provides `ListIterator<Term>` access, term insertion/combination (`addTerm`), polynomial string formatting (`toString`), polynomial addition (`add`), and polynomial multiplication (`multiply`).
* **`Tester`**: Verifies your `Term` and `Polynomial` behavior across standard cases, like-term combining, edge cases, and extensions.

---

## 2. `Term` Class Specification

Create `Term.java` with the following members:

* **Instance variables:**
  * `private double coefficient`
  * `private int power`
* **Constructor:**
  * `public Term(double coefficient, int power)` — initializes `coefficient` and `power`.
* **Accessors:**
  * `public double getCoefficient()` — returns `coefficient`.
  * `public int getPower()` — returns `power`.
* **Adding like terms:**
  * `public Term add(Term other)` — returns a **new** `Term` whose coefficient is `this.coefficient + other.coefficient` and whose power is `this.power`. You may assume `this.power == other.power` (like powers).
* **String representation:**
  * `public String toString()` — returns a clear string for the term (for example, `3.0x^2`, `2.0x` for power `1`, or `5.0` for power `0`).

---

## 3. `Polynomial` Class Specification

Create `Polynomial.java` backed by a `LinkedList<Term>`:

* **Instance variable:**
  * `private LinkedList<Term> terms`
* **Constructor:**
  * `public Polynomial()` — initializes `terms` as an empty `LinkedList<Term>`.
* **Iterator access:**
  * `public ListIterator<Term> iterator()` — returns `terms.listIterator()`.
* **Adding/combining a term:**
  * `public void addTerm(double coefficient, int power)` — uses a `ListIterator<Term>` to search existing terms for one with the same `power`.
    * If a matching term is found, combine them with `Term.add(...)` and update the element in place using `iter.set(...)`.
    * If no term with that `power` exists, add a new `Term(coefficient, power)` to the list.
* **String representation:**
  * `public String toString()` — uses an iterator (`iterator()` or `terms.iterator()`) to traverse the terms and join them with `" + "` **between** terms—never at the very start or very end. Return `"0"` if the polynomial has no terms.
* **Polynomial addition:**
  * `public Polynomial add(Polynomial other)` — returns a **new** `Polynomial` containing the sum of `this` and `other` without mutating `this` or `other`.
* **Polynomial multiplication:**
  * `public Polynomial multiply(Polynomial other)` — returns a **new** `Polynomial` containing the product of `this` and `other` without mutating either input polynomial. Multiply terms across both polynomials and use `addTerm` so like powers are combined.

---

## 4. Recommended Implementation Order

1. **Build & test `Term` first:** Write the constructor, `getCoefficient()`, `getPower()`, `add(Term)`, and `toString()`, and test them in `Tester`.
2. **Set up `Polynomial` skeleton & `iterator()`:** Declare `private LinkedList<Term> terms`, initialize it in `Polynomial()`, and implement `iterator()`.
3. **Implement `addTerm` and `toString`:** Use a `ListIterator<Term>` in `addTerm` to locate matching powers or append a new term, and use an iterator in `toString` to format terms cleanly with `" + "` between them.
4. **Implement `add(Polynomial)` and `multiply(Polynomial)`:** Build new `Polynomial` instances

---


## 5. Extensions (If You Finish Early)

* **Sort by Descending Degree:** Add a method (such as `sortByDegree()`) that sorts the terms in descending order of `power` using a `Comparator<Term>`.
* **Pascal's Triangle:** Use `Polynomial` to generate rows of Pascal's triangle.