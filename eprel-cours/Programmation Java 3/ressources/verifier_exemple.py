#!/usr/bin/env python3
"""Petite vérification facultative du contrat avec votre propre JAR."""
import json, subprocess, sys
from pathlib import Path
root=Path(__file__).resolve().parent
jar=Path(sys.argv[1]).resolve() if len(sys.argv)>1 else root/'robot.jar'
level=root/'levels/01_premiere_livraison.json'
if not jar.is_file():sys.exit('Utilisation : python3 verifier_exemple.py chemin/vers/robot.jar')
actions=['DROITE','RAMASSER','DROITE','DEPOSER']
expected={'position':[1,3],'energie':4,'colisPorte':False,'colisAuSol':[],'colisLivres':1,'cles':0,'clesAuSol':[],'portesOuvertes':[],'gagne':True}

def run(mode, payload=None):
 try:
  p=subprocess.run(['java','-jar',str(jar),str(level),mode],input=json.dumps(payload) if payload is not None else '',text=True,capture_output=True,timeout=15)
  if p.returncode: raise ValueError('code '+str(p.returncode)+' ; '+p.stderr)
  return json.loads(p.stdout)
 except (OSError,ValueError,subprocess.TimeoutExpired) as e:
  sys.exit('Erreur '+mode+' : '+str(e))

test=run('--test',{'actions':actions})
errors=[k for k,v in expected.items() if k not in test or type(test[k])!=type(v) or test[k]!=v]
print('Mode --test :', 'OK' if not errors else 'écarts dans '+', '.join(errors))
sol=run('--solve')
valid=sol.get('statut')=='solution' and sol.get('actions')==actions and type(sol.get('etatsExplores')) is int and sol['etatsExplores']>=1
print('Mode --solve :','OK' if valid else 'réponse incorrecte : '+str(sol))
if errors or not valid:sys.exit(1)
print('Ces deux exemples ne remplacent pas vos autres tests.')
