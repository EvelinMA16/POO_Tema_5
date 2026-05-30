using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Reflection.Emit;
using System.Text;
using System.Windows.Forms;

namespace MenuPrincipal
{
    public partial class Division : Form
    {
        public Division()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            try
            {
                int numero1 = int.Parse(tfNumero1.Text);
                int numero2 = int.Parse(tfNumero2.Text);
                double resultado = numero1 / numero2;
                label3.Text = (" El resultado es : " + resultado);

            }
            catch (FormatException ex)
            {
                label3.Text = ("Ingresa solo numeros");
            }
            catch (Exception ex)
            {
                label3.Text = ("No se puede dividir por cero");
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }
    }
}

