import edu.internet2.jenkins.DockerBuild

def call(env){
  build = new DockerBuild(env)
  echo build.maintainer()
  echo build.imagename()
  echo build.tag()
}