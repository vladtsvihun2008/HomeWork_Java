package semester1.practice11.homework;

public class Task2ArrayListCapacityAndDynamicGrowth {
    static class MyArrayList<E> {
        private static final int DEFAULT_CAPACITY = 10;
        private Object[] elementData = new Object[DEFAULT_CAPACITY];
        private int size;
        private int resizeCount;
        private int totalElementsCopied;

        private void ensureCapacity() {
            if (size < elementData.length) return;
            int oldCapacity = elementData.length;
            int newCapacity = oldCapacity + (oldCapacity >> 1);
            if (newCapacity <= oldCapacity) {
                newCapacity = oldCapacity + 1;
            }
            Object[] newBuffer = new Object[newCapacity];
            System.arraycopy(elementData, 0, newBuffer, 0, size);
            elementData = newBuffer;
            resizeCount++;
            totalElementsCopied += size;
            System.out.println("Розширення: " + oldCapacity + " -> " + newCapacity);
        }

        public void add(E element) {
            ensureCapacity();
            elementData[size++] = element;
        }

        public void add(int index, E element) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException(index);
            ensureCapacity();
            System.arraycopy(elementData, index, elementData, index + 1, size - index);
            elementData[index] = element;
            size++;
        }

        public E remove(int index) {
            E old = get(index);
            int numMoved = size - index - 1;
            if (numMoved > 0) {
                System.arraycopy(elementData, index + 1, elementData, index, numMoved);
            }
            elementData[--size] = null;
            return old;
        }

        @SuppressWarnings("unchecked")
        public E get(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index);
            return (E) elementData[index];
        }

        public int size() { return size; }
        public int getCapacity() { return elementData.length; }

        public void trimToSize() {
            Object[] newBuffer = new Object[size];
            System.arraycopy(elementData, 0, newBuffer, 0, size);
            elementData = newBuffer;
        }
    }

    public static void main(String[] args) {
        MyArrayList<String> list = new MyArrayList<>();
        System.out.println("Початок: size = " + list.size() + ", capacity = " + list.getCapacity());
        for (int i = 1; i <= 35; i++) {
            list.add("Block-" + i);
        }
        list.add(0, "HEADER");
        System.out.println("Видалено: " + list.remove(5));
        System.out.println("Перший: " + list.get(0) + ", останній: " + list.get(list.size() - 1));
        System.out.println("size = " + list.size() + ", capacity = " + list.getCapacity());
        System.out.println("Розширень: " + list.resizeCount + ", скопійовано елементів: " + list.totalElementsCopied);
        list.trimToSize();
        System.out.println("Після trimToSize: size = " + list.size() + ", capacity = " + list.getCapacity());
    }
}
