import chisel3._
import chisel3.util._


class PC extends Module {
    val io = IO(new Bundle{
        val input_address = Input(UInt(32.W))
        val stall = Input(Bool())

        val output_value_pc = Output(UInt(32.W))
    })

    val pc_reg = RegInit(UInt(32.W), 0.U)

    when(io.stall === true.B){
        pc_reg := pc_reg
    }
    .elsewhen(io.input_address =/= 0.U(32.W)){
        pc_reg := io.input_address
    }
    .otherwise {
        pc_reg := pc_reg + 4.U(32.W)
    }

    io.output_value_pc := pc_reg
}
