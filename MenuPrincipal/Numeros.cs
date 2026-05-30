using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPrincipal
{
    public partial class Numeros : Form
    {
        public Numeros()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            int[] numeros = { 10, 20, 30, 5, 7, 100 };

            try
            {
                int Numero = int.Parse(txNumero.Text);

                label4.Text = "Número: " + numeros[Numero];
            }
            catch (IndexOutOfRangeException)
            {
                label4.Text = "Error: posición fuera del arreglo.";
            }
            catch (FormatException)
            {
                label4.Text = "Error: ingresa un número válido.";
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }

        private void Numeros_Load(object sender, EventArgs e)
        {

        }
    }
}
        
    

