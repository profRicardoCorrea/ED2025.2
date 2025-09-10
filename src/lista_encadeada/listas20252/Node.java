package lista_encadeada.listas20252;

class Node<T> {
    T data;
    Node<T> next;
    Node<T> prev; // usado apenas na lista duplamente encadeada

    Node(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
