import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
classpath = ROOT / (sys.argv[1] if len(sys.argv) > 1 else "out")
cases=[
('versionador.VersionadorAPP','8\nPUBLICAR 12\nPUBLICAR 20\nINSTALAR 18\nPUBLICAR 16\nINSTALAR 18\nRETIRAR 16\nINSTALAR 18\nINSTALAR 5\n','12\n16\n12\nINCOMPATIVEL'),
('versionador.VersionadorAPP','11\nINSTALAR 0\nPUBLICAR 0\nPUBLICAR 0\nINSTALAR 0\nPUBLICAR -5\nINSTALAR -1\nRETIRAR 99\nRETIRAR 0\nINSTALAR 0\nRETIRAR -5\nINSTALAR 0\n','INCOMPATIVEL\n0\n-5\n-5\nINCOMPATIVEL'),
('oficina.OficinaAPP','MODELO 10\nMODELO 20\nAJUSTAR 15\nMODELO 14\nAJUSTAR 15\nDESCONTINUAR 14\nAJUSTAR 19\nFIM\n','10\n14\n20'),
('oficina.OficinaAPP','AJUSTAR 1\nMODELO -2147483648\nMODELO 2147483647\nAJUSTAR 0\nAJUSTAR -2147483648\nDESCONTINUAR 2147483647\nAJUSTAR 0\nDESCONTINUAR -2147483648\nAJUSTAR 0\nFIM\n','SEM_MODELO\n2147483647\n-2147483648\n-2147483648\nSEM_MODELO'),
('trabalhos.ImpressoraAPP','4\n40 12\n10 4\n30 4\n20 8\n','10\n30\n20\n40'),
('trabalhos.ImpressoraAPP','0\n','VAZIA'),
('trabalhos.ImpressoraAPP','3\n9 1\n2 1\n5 1\n','2\n5\n9'),
('monitoria.MonitoriaAPP','5 3\n20 90\n10 90\n30 85\n40 95\n50 80\n','40\n10\n20'),
('monitoria.MonitoriaAPP','3 3\n9 100\n3 100\n1 0\n','3\n9\n1'),
('monitoria.MonitoriaAPP','1 1\n7 0\n','7'),
('revisao.ArvoreRevisaoAPP','','Vazia: -1\nUm no: 0\nPRE 8 3 1 6 10\nEM 1 3 6 8 10\nPOS 1 6 3 10 8\nLARG 8 3 10 1 6\nRetirou 1: 8 3 10 6\nRetirou 3: 8 6 10\nRetirou 8: 10 6\nAltura cadeia: 4'),
('revisao.HeapRevisaoAPP','','peek: 3\npoll: 3\n6\n8\n8\n6\n3\n8\n10'),
('revisao.UniaoAPP','','29'),
('equipamentos.EquipamentosAPP','','Centrifuga\nfalse\nNAO_ENCONTRADO\n20 - Pipeta\n30 - Balanca\n40 - Centrifuga\n50 - Microscopio\n70 - Termometro'),
('caminho.CaminhoAPP','','true\ntrue\nfalse')]
for name,inp,expected in cases:
 p=subprocess.run(['java','-cp',str(classpath),'br.com.edl20262.aplicacoes.'+name],input=inp,text=True,capture_output=True)
 assert p.returncode==0 and p.stdout.strip()==expected,(name,p.stdout,p.stderr)
 print('OK',name)
print(f'{len(cases)} testes aprovados.')
