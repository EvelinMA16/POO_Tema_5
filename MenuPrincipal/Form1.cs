using MenuPrincipal;

namespace MenuPrincipal
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void button6_Click(object sender, EventArgs e)
        {
            Texto texto = new Texto();
            texto.ShowDialog();
        }

        private void button7_Click(object sender, EventArgs e)
        {
            Division division = new Division();
            division.ShowDialog();
        }

        private void button8_Click(object sender, EventArgs e)
        {
            Edades edad = new Edades();
            edad.ShowDialog();
        }

        private void button9_Click(object sender, EventArgs e)
        {
            Archivo archivo = new Archivo();
            archivo.ShowDialog();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            Numeros numero = new Numeros();
            numero.ShowDialog();
        }
    }
}
