package customComboBox;

import javax.swing.JComboBox;

public class combobox<E> extends JComboBox<E> {

    public combobox() {
        setUI(new comboUI());
    }
}
