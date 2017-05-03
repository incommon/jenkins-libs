package edu.internet2.jenkins;

class DockerBuild implements Serializable {
  def steps
  def env
  DockerBuild(env){ this.env = env }
  
  def tag() {
    'latest'
  }
  
  def imagename() {
    readCommonBash('imagename')
  }
  
  def maintainer() {
    readCommonBash('maintainer')
  }
  
  def readCommonBash(String key = 'maintainer') {
    def matcher = readFile('common.bash') =~ (key + '="(.+)"')
    matcher ? matcher[0][1] : 'null'
  }
  
  def build(args){
    
  }
}